package com.coding.mvi_general.internal

import com.coding.common.utils.retryIfError
import com.coding.common.utils.supervisorHandler
import com.coding.common.utils.supervisorLaunch
import com.coding.mvi_general.Mvi
import com.coding.mvi_general.MviAction
import com.coding.mvi_general.MviEffect
import com.coding.mvi_general.MviEvent
import com.coding.mvi_general.MviState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.UNLIMITED
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch


internal class MviImpl
<Action : MviAction, Effect : MviEffect, Event : MviEvent, State : MviState>(
    tag: String,
    defaultState: State,
    scope: CoroutineScope,
    dispatcher: CoroutineDispatcher,
    reducer: (Effect, State) -> State = { _, state -> state },
    bootstrap: suspend () -> Unit = {},
    actor: suspend (Action) -> Unit = {},
) : Mvi<Action, Effect, Event, State> {

    private val logger = MviLogger<Action, Effect, Event, State>(tag)

    private val eventChannel: Channel<Event> = Channel(UNLIMITED)
    private val effectChannel: Channel<Effect> = Channel(UNLIMITED)
    private val actionChannel: Channel<Action> = Channel(UNLIMITED)

    private val _stateFlow = MutableStateFlow(defaultState)
    override val stateFlow: StateFlow<State> = _stateFlow

    override val eventFlow: Flow<Event> by lazy {
        eventChannel
            .receiveAsFlow()
            .onEach(logger::log)
            .flowOn(dispatcher)
    }

    init {
        logger.log(defaultState)
        scope.launch(dispatcher + supervisorHandler(logger::logUnknown)) {
            // Actions
            actionChannel
                .receiveAsFlow()
                .onEach(logger::log)
                .onEach { launchActor(it, actor) }
                .retryIfError()
                .launchIn(this)

            // Effects
            effectChannel
                .receiveAsFlow()
                .onEach(logger::log)
                .map { effect ->
                    val currentState = _stateFlow.value
                    val newState = reducer(effect, currentState)
                    _stateFlow.value = newState
                    newState
                }
                .onEach(logger::log)
                .retryIfError()
                .launchIn(this)

            launchBootstrap(bootstrap)
        }
    }

    override fun push(action: Action) {
        actionChannel.trySend(action)
    }

    override fun push(effect: Effect) {
        effectChannel.trySend(effect)
    }

    override fun push(event: Event) {
        eventChannel.trySend(event)
    }

    private suspend fun launchActor(
        action: Action,
        actor: suspend (Action) -> Unit,
    ) = supervisorLaunch(
        onError = logger::logActor,
        block = { actor(action) }
    )

    private suspend fun launchBootstrap(
        bootstrap: suspend () -> Unit
    ) = supervisorLaunch(
        onError = logger::logBootstrap,
        block = { bootstrap(); logger.logBootstrap() }
    )
}