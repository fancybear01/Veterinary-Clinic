package com.coding.clinic.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.coding.clinic.database.table.appointment.AppointmentEntity
import com.coding.clinic.database.table.appointment.AppointmentsDao
import com.coding.clinic.database.table.medicalcard.MedicalCardEntity
import com.coding.clinic.database.table.medicalcard.MedicalCardsDao
import com.coding.clinic.database.table.patient.PatientEntity
import com.coding.clinic.database.table.patient.PatientsDao

@Database(
    entities = [
        PatientEntity::class,
        AppointmentEntity::class,
        MedicalCardEntity::class,
    ],
    version = DATABASE_VERSION
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun patientsDao(): PatientsDao
    abstract fun appointmentsDao(): AppointmentsDao
    abstract fun medicalCardsDao(): MedicalCardsDao
}

private const val DATABASE_VERSION = 3
