package com.coding.clinic.clinic.di

import com.coding.clinic.clinic.data.repository.AppointmentsRepositoryImpl
import com.coding.clinic.clinic.data.repository.MedicalCardsRepositoryImpl
import com.coding.clinic.clinic.data.repository.PatientsRepositoryImpl
import com.coding.clinic.clinic.domain.repository.AppointmentsRepository
import com.coding.clinic.clinic.domain.repository.MedicalCardsRepository
import com.coding.clinic.clinic.domain.repository.PatientsRepository
import com.coding.clinic.clinic.domain.usecase.DeleteAppointmentUseCase
import com.coding.clinic.clinic.domain.usecase.DeleteMedicalCardUseCase
import com.coding.clinic.clinic.domain.usecase.DeletePatientUseCase
import com.coding.clinic.clinic.domain.usecase.GetMedicalCardsCountUseCase
import com.coding.clinic.clinic.domain.usecase.GetMedicalCardsOnceUseCase
import com.coding.clinic.clinic.domain.usecase.GetPatientUseCase
import com.coding.clinic.clinic.domain.usecase.GetPatientsCountUseCase
import com.coding.clinic.clinic.domain.usecase.GetPatientsOnceUseCase
import com.coding.clinic.clinic.domain.usecase.GetAppointmentsOnceUseCase
import com.coding.clinic.clinic.domain.usecase.ObserveAppointmentsUseCase
import com.coding.clinic.clinic.domain.usecase.ObserveMedicalCardsUseCase
import com.coding.clinic.clinic.domain.usecase.ObservePatientsUseCase
import com.coding.clinic.clinic.domain.usecase.SaveAppointmentUseCase
import com.coding.clinic.clinic.domain.usecase.SaveMedicalCardUseCase
import com.coding.clinic.clinic.domain.usecase.SavePatientUseCase
import org.koin.dsl.module

val clinicModule
    get() = module {
        single<PatientsRepository> { PatientsRepositoryImpl(get()) }
        single<AppointmentsRepository> { AppointmentsRepositoryImpl(get()) }
        single<MedicalCardsRepository> { MedicalCardsRepositoryImpl(get()) }

        single { ObservePatientsUseCase(get()) }
        single { SavePatientUseCase(get()) }
        single { DeletePatientUseCase(get()) }
        single { GetPatientUseCase(get()) }
        single { GetPatientsCountUseCase(get()) }
        single { GetPatientsOnceUseCase(get()) }

        single { ObserveAppointmentsUseCase(get()) }
        single { SaveAppointmentUseCase(get()) }
        single { DeleteAppointmentUseCase(get()) }
        single { GetAppointmentsOnceUseCase(get()) }

        single { ObserveMedicalCardsUseCase(get()) }
        single { SaveMedicalCardUseCase(get()) }
        single { DeleteMedicalCardUseCase(get()) }
        single { GetMedicalCardsCountUseCase(get()) }
        single { GetMedicalCardsOnceUseCase(get()) }
    }
