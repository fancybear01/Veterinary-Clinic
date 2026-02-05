package com.coding.clinic.database.table.medicalcard

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.coding.clinic.database.table.patient.PatientEntity

@Entity(
    tableName = "medical_cards",
    foreignKeys = [
        ForeignKey(
            entity = PatientEntity::class,
            parentColumns = ["id"],
            childColumns = ["patientId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["patientId"])]
)
data class MedicalCardEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val diagnosis: String,
    val treatment: String,
    val visitTime: String,
    val notes: String?,
    val createdAt: Long
)
