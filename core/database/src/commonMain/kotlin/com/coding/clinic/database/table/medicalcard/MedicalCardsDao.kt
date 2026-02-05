package com.coding.clinic.database.table.medicalcard

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicalCardsDao {
    @Query("SELECT * FROM medical_cards ORDER BY createdAt DESC")
    fun getAllMedicalCards(): Flow<List<MedicalCardEntity>>

    @Query("SELECT * FROM medical_cards ORDER BY createdAt DESC")
    suspend fun getAllMedicalCardsOnce(): List<MedicalCardEntity>

    @Query("SELECT * FROM medical_cards WHERE id = :id")
    suspend fun getById(id: String): MedicalCardEntity?

    @Query("SELECT COUNT(*) FROM medical_cards")
    suspend fun count(): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(card: MedicalCardEntity)

    @Delete
    suspend fun delete(card: MedicalCardEntity)
}
