package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.model.Patient
import com.coding.clinic.clinic.domain.repository.PatientsRepository

class GetPatientsOnceUseCase(
    private val repository: PatientsRepository
) {
    suspend operator fun invoke(): List<Patient> = repository.getPatientsOnce()
}
