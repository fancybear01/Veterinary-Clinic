package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.model.Appointment
import com.coding.clinic.clinic.domain.repository.AppointmentsRepository

class SaveAppointmentUseCase(
    private val repository: AppointmentsRepository
) {
    suspend operator fun invoke(appointment: Appointment) {
        repository.saveAppointment(appointment)
    }
}
