package com.coding.clinic.clinic.data.repository

import com.coding.clinic.clinic.data.mapper.toDomain
import com.coding.clinic.clinic.data.mapper.toEntity
import com.coding.clinic.clinic.domain.model.Appointment
import com.coding.clinic.clinic.domain.repository.AppointmentsRepository
import com.coding.clinic.database.table.appointment.AppointmentsDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class AppointmentsRepositoryImpl(
    private val dao: AppointmentsDao
) : AppointmentsRepository {
    override fun observeAppointments(): Flow<List<Appointment>> =
        dao.getAllAppointments().map { list -> list.map { it.toDomain() } }

    override suspend fun getAppointmentsOnce(): List<Appointment> =
        dao.getAllAppointmentsOnce().map { it.toDomain() }

    override suspend fun getAppointment(id: String): Appointment? =
        dao.getById(id)?.toDomain()

    override suspend fun saveAppointment(appointment: Appointment) {
        dao.insert(appointment.toEntity())
    }

    override suspend fun deleteAppointment(appointment: Appointment) {
        dao.delete(appointment.toEntity())
    }
}
