package com.coding.clinic_home_screen_impl.screen.mvi

import com.coding.clinic.clinic.domain.model.Appointment
import com.coding.clinic.clinic.domain.model.MedicalCard
import com.coding.clinic.clinic.domain.model.Patient
import com.coding.mvi_general.MviEffect

internal sealed interface ClinicHomeEffect : MviEffect {
    data class PatientsLoaded(val items: List<Patient>) : ClinicHomeEffect
    data class AppointmentsLoaded(val items: List<Appointment>) : ClinicHomeEffect
    data class MedicalCardsLoaded(val items: List<MedicalCard>) : ClinicHomeEffect
    data class ErrorMessageUpdated(val message: String?) : ClinicHomeEffect

    data class TabSelected(val index: Int) : ClinicHomeEffect
    data class PatientQueryUpdated(val value: String) : ClinicHomeEffect
    data class PatientToDeleteUpdated(val patient: Patient?) : ClinicHomeEffect
    data class PatientFormUpdated(val form: ClinicHomeState.PatientForm) : ClinicHomeEffect
    data class AppointmentFormUpdated(val form: ClinicHomeState.AppointmentForm) : ClinicHomeEffect
    data class MedicalCardFormUpdated(val form: ClinicHomeState.MedicalCardForm) : ClinicHomeEffect
}
