package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.model.Patient
import com.coding.clinic.clinic.domain.repository.PatientsRepository

class GetPatientUseCase(
    private val repository: PatientsRepository
) {
    suspend operator fun invoke(id: String): Patient? = repository.getPatient(id)
}
