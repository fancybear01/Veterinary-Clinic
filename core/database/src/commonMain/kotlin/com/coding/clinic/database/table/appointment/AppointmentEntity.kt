package com.coding.clinic.database.table.appointment

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "appointments")
data class AppointmentEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val doctorName: String,
    val visitTime: String,
    val reason: String,
    val createdAt: Long
)
