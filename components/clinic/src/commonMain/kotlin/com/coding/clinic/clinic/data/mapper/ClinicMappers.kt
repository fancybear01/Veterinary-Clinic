package com.coding.clinic.clinic.data.mapper

import com.coding.clinic.clinic.domain.model.Appointment
import com.coding.clinic.clinic.domain.model.MedicalCard
import com.coding.clinic.clinic.domain.model.Patient
import com.coding.clinic.database.table.appointment.AppointmentEntity
import com.coding.clinic.database.table.medicalcard.MedicalCardEntity
import com.coding.clinic.database.table.patient.PatientEntity

internal fun PatientEntity.toDomain(): Patient = Patient(
    id = id,
    name = name,
    species = species,
    ownerName = ownerName,
    ownerPhone = ownerPhone,
    notes = notes,
    createdAt = createdAt
)

internal fun Patient.toEntity(): PatientEntity = PatientEntity(
    id = id,
    name = name,
    species = species,
    ownerName = ownerName,
    ownerPhone = ownerPhone,
    notes = notes,
    createdAt = createdAt
)

internal fun AppointmentEntity.toDomain(): Appointment = Appointment(
    id = id,
    patientId = patientId,
    doctorName = doctorName,
    visitTime = visitTime,
    reason = reason,
    createdAt = createdAt
)

internal fun Appointment.toEntity(): AppointmentEntity = AppointmentEntity(
    id = id,
    patientId = patientId,
    doctorName = doctorName,
    visitTime = visitTime,
    reason = reason,
    createdAt = createdAt
)

internal fun MedicalCardEntity.toDomain(): MedicalCard = MedicalCard(
    id = id,
    patientId = patientId,
    diagnosis = diagnosis,
    treatment = treatment,
    visitTime = visitTime,
    notes = notes,
    createdAt = createdAt
)

internal fun MedicalCard.toEntity(): MedicalCardEntity = MedicalCardEntity(
    id = id,
    patientId = patientId,
    diagnosis = diagnosis,
    treatment = treatment,
    visitTime = visitTime,
    notes = notes,
    createdAt = createdAt
)
