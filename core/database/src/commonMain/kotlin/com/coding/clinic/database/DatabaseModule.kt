package com.coding.clinic.database

import com.coding.clinic.database.table.appointment.AppointmentsDao
import com.coding.clinic.database.table.medicalcard.MedicalCardsDao
import com.coding.clinic.database.table.patient.PatientsDao

val databaseModule
    get() = platformDatabaseModule(fileName = "database.db")
        .apply {
            single<PatientsDao> { get<AppDatabase>().patientsDao() }
            single<AppointmentsDao> { get<AppDatabase>().appointmentsDao() }
            single<MedicalCardsDao> { get<AppDatabase>().medicalCardsDao() }
        }