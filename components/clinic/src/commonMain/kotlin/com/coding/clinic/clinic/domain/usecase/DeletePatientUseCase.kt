package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.model.Patient
import com.coding.clinic.clinic.domain.repository.PatientsRepository

class DeletePatientUseCase(
    private val repository: PatientsRepository
) {
    suspend operator fun invoke(patient: Patient) {
        repository.deletePatient(patient)
    }
}
