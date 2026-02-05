package com.coding.clinic_home_screen_impl.screen.mvi

import com.coding.clinic.clinic.domain.model.Appointment
import com.coding.clinic.clinic.domain.model.MedicalCard
import com.coding.clinic.clinic.domain.model.Patient
import com.coding.mvi_general.MviState

internal data class ClinicHomeState(
    val selectedTab: Int,
    val errorMessage: String?,
    val patients: List<Patient>,
    val appointments: List<Appointment>,
    val medicalCards: List<MedicalCard>,
    val patientQuery: String,
    val patientToDelete: Patient?,
    val patientForm: PatientForm,
    val appointmentForm: AppointmentForm,
    val medicalCardForm: MedicalCardForm
) : MviState {
    data class PatientForm(
        val editingId: String?,
        val name: String,
        val species: String,
        val ownerName: String,
        val ownerPhone: String,
        val notes: String
    )

    data class AppointmentForm(
        val editingId: String?,
        val patientId: String,
        val doctorName: String,
        val visitTime: String,
        val reason: String
    )

    data class MedicalCardForm(
        val editingId: String?,
        val patientId: String,
        val diagnosis: String,
        val treatment: String,
        val visitTime: String,
        val notes: String
    )

    companion object {
        val DEFAULT = ClinicHomeState(
            selectedTab = 0,
            errorMessage = null,
            patients = emptyList(),
            appointments = emptyList(),
            medicalCards = emptyList(),
            patientQuery = "",
            patientToDelete = null,
            patientForm = PatientForm(
                editingId = null,
                name = "",
                species = "",
                ownerName = "",
                ownerPhone = "",
                notes = ""
            ),
            appointmentForm = AppointmentForm(
                editingId = null,
                patientId = "",
                doctorName = "",
                visitTime = "",
                reason = ""
            ),
            medicalCardForm = MedicalCardForm(
                editingId = null,
                patientId = "",
                diagnosis = "",
                treatment = "",
                visitTime = "",
                notes = ""
            )
        )
    }
}
