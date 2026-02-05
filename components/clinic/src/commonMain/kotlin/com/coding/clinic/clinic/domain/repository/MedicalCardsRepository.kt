package com.coding.clinic.clinic.domain.repository

import com.coding.clinic.clinic.domain.model.MedicalCard
import kotlinx.coroutines.flow.Flow

interface MedicalCardsRepository {
    fun observeMedicalCards(): Flow<List<MedicalCard>>
    suspend fun getMedicalCardsOnce(): List<MedicalCard>
    suspend fun getMedicalCard(id: String): MedicalCard?
    suspend fun countMedicalCards(): Long
    suspend fun saveMedicalCard(card: MedicalCard)
    suspend fun deleteMedicalCard(card: MedicalCard)
}
