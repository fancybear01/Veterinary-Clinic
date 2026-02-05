package com.coding.clinic.clinic.domain.repository

import com.coding.clinic.clinic.domain.model.Appointment
import kotlinx.coroutines.flow.Flow

interface AppointmentsRepository {
    fun observeAppointments(): Flow<List<Appointment>>
    suspend fun getAppointmentsOnce(): List<Appointment>
    suspend fun getAppointment(id: String): Appointment?
    suspend fun saveAppointment(appointment: Appointment)
    suspend fun deleteAppointment(appointment: Appointment)
}
