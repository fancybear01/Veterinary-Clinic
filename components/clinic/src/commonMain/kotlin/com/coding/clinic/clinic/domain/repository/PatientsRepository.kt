package com.coding.clinic.clinic.domain.repository

import com.coding.clinic.clinic.domain.model.Patient
import kotlinx.coroutines.flow.Flow

interface PatientsRepository {
    fun observePatients(): Flow<List<Patient>>
    suspend fun getPatientsOnce(): List<Patient>
    suspend fun getPatient(id: String): Patient?
    suspend fun countPatients(): Long
    suspend fun savePatient(patient: Patient)
    suspend fun deletePatient(patient: Patient)
}
