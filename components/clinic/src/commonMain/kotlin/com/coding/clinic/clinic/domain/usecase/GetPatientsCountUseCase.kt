package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.repository.PatientsRepository

class GetPatientsCountUseCase(
    private val repository: PatientsRepository
) {
    suspend operator fun invoke(): Long = repository.countPatients()
}
