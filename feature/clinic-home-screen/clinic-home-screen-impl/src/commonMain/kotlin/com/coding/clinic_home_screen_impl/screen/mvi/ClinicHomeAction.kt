package com.coding.clinic_home_screen_impl.screen.mvi

import com.coding.clinic.clinic.domain.model.Appointment
import com.coding.clinic.clinic.domain.model.MedicalCard
import com.coding.clinic.clinic.domain.model.Patient
import com.coding.mvi_general.MviAction

internal sealed interface ClinicHomeAction : MviAction {
    data class TabSelected(val index: Int) : ClinicHomeAction

    data class PatientQueryChanged(val value: String) : ClinicHomeAction
    data class PatientNameChanged(val value: String) : ClinicHomeAction
    data class PatientSpeciesChanged(val value: String) : ClinicHomeAction
    data class PatientOwnerNameChanged(val value: String) : ClinicHomeAction
    data class PatientOwnerPhoneChanged(val value: String) : ClinicHomeAction
    data class PatientNotesChanged(val value: String) : ClinicHomeAction
    data object PatientSaveClicked : ClinicHomeAction
    data object PatientClearClicked : ClinicHomeAction
    data class PatientEditClicked(val patient: Patient) : ClinicHomeAction
    data class PatientDeleteClicked(val patient: Patient) : ClinicHomeAction
    data object PatientConfirmDelete : ClinicHomeAction
    data object PatientCancelDelete : ClinicHomeAction

    data class AppointmentPatientIdChanged(val value: String) : ClinicHomeAction
    data class AppointmentDoctorNameChanged(val value: String) : ClinicHomeAction
    data class AppointmentVisitTimeChanged(val value: String) : ClinicHomeAction
    data class AppointmentReasonChanged(val value: String) : ClinicHomeAction
    data object AppointmentSaveClicked : ClinicHomeAction
    data object AppointmentClearClicked : ClinicHomeAction
    data class AppointmentEditClicked(val appointment: Appointment) : ClinicHomeAction
    data class AppointmentDeleteClicked(val appointment: Appointment) : ClinicHomeAction

    data class MedicalCardPatientIdChanged(val value: String) : ClinicHomeAction
    data class MedicalCardDiagnosisChanged(val value: String) : ClinicHomeAction
    data class MedicalCardTreatmentChanged(val value: String) : ClinicHomeAction
    data class MedicalCardVisitTimeChanged(val value: String) : ClinicHomeAction
    data class MedicalCardNotesChanged(val value: String) : ClinicHomeAction
    data object MedicalCardSaveClicked : ClinicHomeAction
    data object MedicalCardClearClicked : ClinicHomeAction
    data class MedicalCardEditClicked(val card: MedicalCard) : ClinicHomeAction
    data class MedicalCardDeleteClicked(val card: MedicalCard) : ClinicHomeAction
}
