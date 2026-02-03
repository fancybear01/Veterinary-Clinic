package com.coding.clinic.clinic.domain.model

data class Patient(
    val id: String,
    val name: String,
    val species: String,
    val ownerName: String,
    val ownerPhone: String,
    val notes: String?,
    val createdAt: Long
)
