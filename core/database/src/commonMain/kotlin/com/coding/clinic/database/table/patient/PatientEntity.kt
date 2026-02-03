package com.coding.clinic.database.table.patient

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patients")
data class PatientEntity(
    @PrimaryKey val id: String,
    val name: String,
    val species: String,
    val ownerName: String,
    val ownerPhone: String,
    val notes: String?,
    val createdAt: Long
)
