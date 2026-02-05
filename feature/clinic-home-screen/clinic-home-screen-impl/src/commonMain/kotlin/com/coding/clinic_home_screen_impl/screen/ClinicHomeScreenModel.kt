@file:OptIn(kotlin.time.ExperimentalTime::class)

package com.coding.clinic_home_screen_impl.screen

import cafe.adriel.voyager.core.model.screenModelScope
import com.coding.clinic.clinic.domain.model.Appointment
import com.coding.clinic.clinic.domain.model.MedicalCard
import com.coding.clinic.clinic.domain.model.Patient
import com.coding.clinic.clinic.domain.usecase.DeleteAppointmentUseCase
import com.coding.clinic.clinic.domain.usecase.DeleteMedicalCardUseCase
import com.coding.clinic.clinic.domain.usecase.DeletePatientUseCase
import com.coding.clinic.clinic.domain.usecase.GetPatientUseCase
import com.coding.clinic.clinic.domain.usecase.ObserveAppointmentsUseCase
import com.coding.clinic.clinic.domain.usecase.ObserveMedicalCardsUseCase
import com.coding.clinic.clinic.domain.usecase.ObservePatientsUseCase
import com.coding.clinic.clinic.domain.usecase.SaveAppointmentUseCase
import com.coding.clinic.clinic.domain.usecase.SaveMedicalCardUseCase
import com.coding.clinic.clinic.domain.usecase.SavePatientUseCase

import com.coding.clinic_home_screen_impl.screen.mvi.ClinicHomeAction
import com.coding.clinic_home_screen_impl.screen.mvi.ClinicHomeEffect
import com.coding.clinic_home_screen_impl.screen.mvi.ClinicHomeEvent
import com.coding.clinic_home_screen_impl.screen.mvi.ClinicHomeState
import com.coding.mvi_koin_voyager.MviModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlin.random.Random

internal class ClinicHomeScreenModel(
    tag: String,
    private val observePatientsUseCase: ObservePatientsUseCase,
    private val observeAppointmentsUseCase: ObserveAppointmentsUseCase,
    private val observeMedicalCardsUseCase: ObserveMedicalCardsUseCase,
    private val savePatientUseCase: SavePatientUseCase,
    private val deletePatientUseCase: DeletePatientUseCase,
    private val saveAppointmentUseCase: SaveAppointmentUseCase,
    private val deleteAppointmentUseCase: DeleteAppointmentUseCase,
    private val saveMedicalCardUseCase: SaveMedicalCardUseCase,
    private val deleteMedicalCardUseCase: DeleteMedicalCardUseCase,
    private val getPatientUseCase: GetPatientUseCase
) : MviModel<ClinicHomeAction, ClinicHomeEffect, ClinicHomeEvent, ClinicHomeState>(
    defaultState = ClinicHomeState.DEFAULT,
    tag = tag,
) {
    override suspend fun bootstrap() {
        observePatientsUseCase()
            .onEach { items -> push(ClinicHomeEffect.PatientsLoaded(items)) }
            .launchIn(screenModelScope)

        observeAppointmentsUseCase()
            .onEach { items -> push(ClinicHomeEffect.AppointmentsLoaded(items)) }
            .launchIn(screenModelScope)

        observeMedicalCardsUseCase()
            .onEach { items -> push(ClinicHomeEffect.MedicalCardsLoaded(items)) }
            .launchIn(screenModelScope)
    }

    override fun reducer(effect: ClinicHomeEffect, previousState: ClinicHomeState): ClinicHomeState =
        when (effect) {
            is ClinicHomeEffect.PatientsLoaded -> previousState.copy(patients = effect.items)
            is ClinicHomeEffect.AppointmentsLoaded -> previousState.copy(appointments = effect.items)
            is ClinicHomeEffect.MedicalCardsLoaded -> previousState.copy(medicalCards = effect.items)
            is ClinicHomeEffect.ErrorMessageUpdated -> previousState.copy(errorMessage = effect.message)
            is ClinicHomeEffect.TabSelected -> previousState.copy(selectedTab = effect.index)
            is ClinicHomeEffect.PatientQueryUpdated -> previousState.copy(patientQuery = effect.value)
            is ClinicHomeEffect.PatientToDeleteUpdated -> previousState.copy(patientToDelete = effect.patient)
            is ClinicHomeEffect.PatientFormUpdated -> previousState.copy(patientForm = effect.form)
            is ClinicHomeEffect.AppointmentFormUpdated -> previousState.copy(appointmentForm = effect.form)
            is ClinicHomeEffect.MedicalCardFormUpdated -> previousState.copy(medicalCardForm = effect.form)
        }

    override suspend fun actor(action: ClinicHomeAction) {
        when (action) {
            is ClinicHomeAction.TabSelected ->
                push(ClinicHomeEffect.TabSelected(action.index))

            is ClinicHomeAction.PatientQueryChanged ->
                push(ClinicHomeEffect.PatientQueryUpdated(action.value))

            is ClinicHomeAction.PatientNameChanged -> updatePatientForm { it.copy(name = action.value) }
            is ClinicHomeAction.PatientSpeciesChanged -> updatePatientForm { it.copy(species = action.value) }
            is ClinicHomeAction.PatientOwnerNameChanged -> updatePatientForm { it.copy(ownerName = action.value) }
            is ClinicHomeAction.PatientOwnerPhoneChanged -> updatePatientForm { it.copy(ownerPhone = action.value) }
            is ClinicHomeAction.PatientNotesChanged -> updatePatientForm { it.copy(notes = action.value) }
            ClinicHomeAction.PatientClearClicked -> clearPatientForm()
            is ClinicHomeAction.PatientEditClicked -> loadPatientForm(action.patient)
            is ClinicHomeAction.PatientDeleteClicked -> push(ClinicHomeEffect.PatientToDeleteUpdated(action.patient))
            ClinicHomeAction.PatientCancelDelete -> push(ClinicHomeEffect.PatientToDeleteUpdated(null))
            ClinicHomeAction.PatientConfirmDelete -> {
                val patient = stateFlow.value.patientToDelete
                if (patient != null) {
                    deletePatientUseCase(patient)
                }
                push(ClinicHomeEffect.PatientToDeleteUpdated(null))
            }
            ClinicHomeAction.PatientSaveClicked -> savePatient()

            is ClinicHomeAction.AppointmentPatientIdChanged -> updateAppointmentForm { it.copy(patientId = action.value) }
            is ClinicHomeAction.AppointmentDoctorNameChanged -> updateAppointmentForm { it.copy(doctorName = action.value) }
            is ClinicHomeAction.AppointmentVisitTimeChanged -> updateAppointmentForm { it.copy(visitTime = action.value) }
            is ClinicHomeAction.AppointmentReasonChanged -> updateAppointmentForm { it.copy(reason = action.value) }
            ClinicHomeAction.AppointmentClearClicked -> clearAppointmentForm()
            is ClinicHomeAction.AppointmentEditClicked -> loadAppointmentForm(action.appointment)
            is ClinicHomeAction.AppointmentDeleteClicked -> deleteAppointmentUseCase(action.appointment)
            ClinicHomeAction.AppointmentSaveClicked -> saveAppointment()

            is ClinicHomeAction.MedicalCardPatientIdChanged -> updateMedicalCardForm { it.copy(patientId = action.value) }
            is ClinicHomeAction.MedicalCardDiagnosisChanged -> updateMedicalCardForm { it.copy(diagnosis = action.value) }
            is ClinicHomeAction.MedicalCardTreatmentChanged -> updateMedicalCardForm { it.copy(treatment = action.value) }
            is ClinicHomeAction.MedicalCardVisitTimeChanged -> updateMedicalCardForm { it.copy(visitTime = action.value) }
            is ClinicHomeAction.MedicalCardNotesChanged -> updateMedicalCardForm { it.copy(notes = action.value) }
            ClinicHomeAction.MedicalCardClearClicked -> clearMedicalCardForm()
            is ClinicHomeAction.MedicalCardEditClicked -> loadMedicalCardForm(action.card)
            is ClinicHomeAction.MedicalCardDeleteClicked -> deleteMedicalCardUseCase(action.card)
            ClinicHomeAction.MedicalCardSaveClicked -> saveMedicalCard()
        }
    }

    private fun updatePatientForm(update: (ClinicHomeState.PatientForm) -> ClinicHomeState.PatientForm) {
        push(ClinicHomeEffect.ErrorMessageUpdated(null))
        push(ClinicHomeEffect.PatientFormUpdated(update(stateFlow.value.patientForm)))
    }

    private fun updateAppointmentForm(update: (ClinicHomeState.AppointmentForm) -> ClinicHomeState.AppointmentForm) {
        push(ClinicHomeEffect.ErrorMessageUpdated(null))
        push(ClinicHomeEffect.AppointmentFormUpdated(update(stateFlow.value.appointmentForm)))
    }

    private fun updateMedicalCardForm(update: (ClinicHomeState.MedicalCardForm) -> ClinicHomeState.MedicalCardForm) {
        push(ClinicHomeEffect.ErrorMessageUpdated(null))
        push(ClinicHomeEffect.MedicalCardFormUpdated(update(stateFlow.value.medicalCardForm)))
    }

    private fun clearPatientForm() {
        push(ClinicHomeEffect.ErrorMessageUpdated(null))
        push(ClinicHomeEffect.PatientFormUpdated(ClinicHomeState.DEFAULT.patientForm))
    }

    private fun clearAppointmentForm() {
        push(ClinicHomeEffect.ErrorMessageUpdated(null))
        push(ClinicHomeEffect.AppointmentFormUpdated(ClinicHomeState.DEFAULT.appointmentForm))
    }

    private fun clearMedicalCardForm() {
        push(ClinicHomeEffect.ErrorMessageUpdated(null))
        push(ClinicHomeEffect.MedicalCardFormUpdated(ClinicHomeState.DEFAULT.medicalCardForm))
    }

    private fun loadPatientForm(patient: Patient) {
        push(
            ClinicHomeEffect.PatientFormUpdated(
                ClinicHomeState.PatientForm(
                    editingId = patient.id,
                    name = patient.name,
                    species = patient.species,
                    ownerName = patient.ownerName,
                    ownerPhone = patient.ownerPhone,
                    notes = patient.notes.orEmpty()
                )
            )
        )
    }

    private fun loadAppointmentForm(appointment: Appointment) {
        push(
            ClinicHomeEffect.AppointmentFormUpdated(
                ClinicHomeState.AppointmentForm(
                    editingId = appointment.id,
                    patientId = appointment.patientId,
                    doctorName = appointment.doctorName,
                    visitTime = appointment.visitTime,
                    reason = appointment.reason
                )
            )
        )
    }

    private fun loadMedicalCardForm(card: MedicalCard) {
        push(
            ClinicHomeEffect.MedicalCardFormUpdated(
                ClinicHomeState.MedicalCardForm(
                    editingId = card.id,
                    patientId = card.patientId,
                    diagnosis = card.diagnosis,
                    treatment = card.treatment,
                    visitTime = card.visitTime,
                    notes = card.notes.orEmpty()
                )
            )
        )
    }

    private suspend fun savePatient() {
        val form = stateFlow.value.patientForm
        if (form.name.isBlank() || form.species.isBlank()) {
            push(ClinicHomeEffect.ErrorMessageUpdated("Введите кличку и вид."))
            return
        }
        val now = kotlin.time.Clock.System.now().toEpochMilliseconds()
        val patient = Patient(
            id = form.editingId ?: newId(),
            name = form.name.trim(),
            species = form.species.trim(),
            ownerName = form.ownerName.trim(),
            ownerPhone = form.ownerPhone.trim(),
            notes = form.notes.trim().ifEmpty { null },
            createdAt = now
        )
        savePatientUseCase(patient)
        clearPatientForm()
    }

    private suspend fun saveAppointment() {
        val form = stateFlow.value.appointmentForm
        if (form.patientId.isBlank() || form.doctorName.isBlank()) {
            push(ClinicHomeEffect.ErrorMessageUpdated("Введите ID пациента и врача."))
            return
        }
        if (getPatientUseCase(form.patientId.trim()) == null) {
            push(ClinicHomeEffect.ErrorMessageUpdated("Пациент не найден."))
            return
        }
        val now = kotlin.time.Clock.System.now().toEpochMilliseconds()
        val appointment = Appointment(
            id = form.editingId ?: newId(),
            patientId = form.patientId.trim(),
            doctorName = form.doctorName.trim(),
            visitTime = form.visitTime.trim(),
            reason = form.reason.trim(),
            createdAt = now
        )
        saveAppointmentUseCase(appointment)
        clearAppointmentForm()
    }

    private suspend fun saveMedicalCard() {
        val form = stateFlow.value.medicalCardForm
        if (form.patientId.isBlank() || form.diagnosis.isBlank()) {
            push(ClinicHomeEffect.ErrorMessageUpdated("Введите ID пациента и диагноз."))
            return
        }
        if (getPatientUseCase(form.patientId.trim()) == null) {
            push(ClinicHomeEffect.ErrorMessageUpdated("Пациент не найден."))
            return
        }
        val now = kotlin.time.Clock.System.now().toEpochMilliseconds()
        val card = MedicalCard(
            id = form.editingId ?: newId(),
            patientId = form.patientId.trim(),
            diagnosis = form.diagnosis.trim(),
            treatment = form.treatment.trim(),
            visitTime = form.visitTime.trim(),
            notes = form.notes.trim().ifEmpty { null },
            createdAt = now
        )
        saveMedicalCardUseCase(card)
        clearMedicalCardForm()
    }

    private fun newId(): String = Random.nextLong().toString()
}
