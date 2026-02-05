package com.coding.clinic.clinic.data.repository

import com.coding.clinic.clinic.data.mapper.toDomain
import com.coding.clinic.clinic.data.mapper.toEntity
import com.coding.clinic.clinic.domain.model.Patient
import com.coding.clinic.clinic.domain.repository.PatientsRepository
import com.coding.clinic.database.table.patient.PatientsDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class PatientsRepositoryImpl(
    private val dao: PatientsDao
) : PatientsRepository {
    override fun observePatients(): Flow<List<Patient>> =
        dao.getAllPatients().map { list -> list.map { it.toDomain() } }

    override suspend fun getPatientsOnce(): List<Patient> =
        dao.getAllPatientsOnce().map { it.toDomain() }

    override suspend fun getPatient(id: String): Patient? =
        dao.getById(id)?.toDomain()

    override suspend fun countPatients(): Long = dao.count()

    override suspend fun savePatient(patient: Patient) {
        dao.insert(patient.toEntity())
    }

    override suspend fun deletePatient(patient: Patient) {
        dao.delete(patient.toEntity())
    }
}
