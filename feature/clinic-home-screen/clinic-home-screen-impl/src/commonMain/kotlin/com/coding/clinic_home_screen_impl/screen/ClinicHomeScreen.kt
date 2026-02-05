@file:OptIn(kotlin.time.ExperimentalTime::class)

package com.coding.clinic_home_screen_impl.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.coding.clinic_home_screen_impl.screen.compose.AppointmentsTab
import com.coding.clinic_home_screen_impl.screen.compose.DeleteConfirmationDialog
import com.coding.clinic_home_screen_impl.screen.compose.MedicalCardsTab
import com.coding.clinic_home_screen_impl.screen.compose.PatientsTab
import com.coding.clinic_home_screen_impl.screen.mvi.ClinicHomeAction
import com.coding.clinic_home_screen_impl.screen.mvi.ClinicHomeEvent
import com.coding.clinic_home_screen_impl.screen.mvi.ClinicHomeState
import com.coding.mvi_koin_voyager.MviView
import kotlinx.coroutines.flow.Flow

internal class ClinicHomeScreen :
    MviView<ClinicHomeAction, ClinicHomeEvent, ClinicHomeState> {

    @Composable
    override fun content(
        state: ClinicHomeState,
        eventFlow: Flow<ClinicHomeEvent>,
        pushAction: (ClinicHomeAction) -> Unit
    ) {
        ClinicHomeScreenContent(
            state = state,
            onAction = pushAction
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ClinicHomeScreenContent(
    state: ClinicHomeState,
    onAction: (ClinicHomeAction) -> Unit
) {
    if (state.patientToDelete != null) {
        DeleteConfirmationDialog(
            patientName = state.patientToDelete.name,
            onConfirm = { onAction(ClinicHomeAction.PatientConfirmDelete) },
            onDismiss = { onAction(ClinicHomeAction.PatientCancelDelete) }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(text = "Ветеринарная клиника") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            TabRow(selectedTabIndex = state.selectedTab) {
                Tab(
                    selected = state.selectedTab == 0,
                    onClick = { onAction(ClinicHomeAction.TabSelected(0)) },
                    text = { Text("Пациенты") }
                )
                Tab(
                    selected = state.selectedTab == 1,
                    onClick = { onAction(ClinicHomeAction.TabSelected(1)) },
                    text = { Text("Записи") }
                )
                Tab(
                    selected = state.selectedTab == 2,
                    onClick = { onAction(ClinicHomeAction.TabSelected(2)) },
                    text = { Text("Медкарты") }
                )
            }

            when (state.selectedTab) {
                0 -> PatientsTab(state, onAction)
                1 -> AppointmentsTab(state, onAction)
                2 -> MedicalCardsTab(state, onAction)
            }
        }
    }
}
