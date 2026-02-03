package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.model.Patient
import com.coding.clinic.clinic.domain.repository.PatientsRepository
import kotlinx.coroutines.flow.Flow

class ObservePatientsUseCase(
    private val repository: PatientsRepository
) {
    operator fun invoke(): Flow<List<Patient>> = repository.observePatients()
}
