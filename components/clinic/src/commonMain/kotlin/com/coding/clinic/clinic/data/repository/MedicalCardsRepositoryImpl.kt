package com.coding.clinic.clinic.data.repository

import com.coding.clinic.clinic.data.mapper.toDomain
import com.coding.clinic.clinic.data.mapper.toEntity
import com.coding.clinic.clinic.domain.model.MedicalCard
import com.coding.clinic.clinic.domain.repository.MedicalCardsRepository
import com.coding.clinic.database.table.medicalcard.MedicalCardsDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class MedicalCardsRepositoryImpl(
    private val dao: MedicalCardsDao
) : MedicalCardsRepository {
    override fun observeMedicalCards(): Flow<List<MedicalCard>> =
        dao.getAllMedicalCards().map { list -> list.map { it.toDomain() } }

    override suspend fun getMedicalCardsOnce(): List<MedicalCard> =
        dao.getAllMedicalCardsOnce().map { it.toDomain() }

    override suspend fun getMedicalCard(id: String): MedicalCard? =
        dao.getById(id)?.toDomain()

    override suspend fun countMedicalCards(): Long = dao.count()

    override suspend fun saveMedicalCard(card: MedicalCard) {
        dao.insert(card.toEntity())
    }

    override suspend fun deleteMedicalCard(card: MedicalCard) {
        dao.delete(card.toEntity())
    }
}
