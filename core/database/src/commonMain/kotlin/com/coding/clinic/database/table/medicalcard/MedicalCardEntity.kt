package com.coding.clinic.database.table.medicalcard

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medical_cards")
data class MedicalCardEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val diagnosis: String,
    val treatment: String,
    val visitTime: String,
    val notes: String?,
    val createdAt: Long
)
