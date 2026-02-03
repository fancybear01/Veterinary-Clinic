package com.coding.clinic.clinic.domain.model

data class Appointment(
    val id: String,
    val patientId: String,
    val doctorName: String,
    val visitTime: String,
    val reason: String,
    val createdAt: Long
)
