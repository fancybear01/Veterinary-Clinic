package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.model.Patient
import com.coding.clinic.clinic.domain.repository.PatientsRepository

class SavePatientUseCase(
    private val repository: PatientsRepository
) {
    suspend operator fun invoke(patient: Patient) {
        repository.savePatient(patient)
    }
}
