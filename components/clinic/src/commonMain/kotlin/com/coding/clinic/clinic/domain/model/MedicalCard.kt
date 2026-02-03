package com.coding.clinic.clinic.domain.model

data class MedicalCard(
    val id: String,
    val patientId: String,
    val diagnosis: String,
    val treatment: String,
    val visitTime: String,
    val notes: String?,
    val createdAt: Long
)
