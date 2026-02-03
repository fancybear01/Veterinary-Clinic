package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.model.Appointment
import com.coding.clinic.clinic.domain.repository.AppointmentsRepository
import kotlinx.coroutines.flow.Flow

class ObserveAppointmentsUseCase(
    private val repository: AppointmentsRepository
) {
    operator fun invoke(): Flow<List<Appointment>> = repository.observeAppointments()
}
