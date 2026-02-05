package com.coding.clinic.database.table.appointment

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.coding.clinic.database.table.patient.PatientEntity

@Entity(
    tableName = "appointments",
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
data class AppointmentEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val doctorName: String,
    val visitTime: String,
    val reason: String,
    val createdAt: Long
)
