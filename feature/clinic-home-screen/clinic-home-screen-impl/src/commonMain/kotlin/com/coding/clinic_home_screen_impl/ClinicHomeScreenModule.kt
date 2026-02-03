package com.coding.clinic_home_screen_impl

import com.coding.clinic_home_screen_api.ClinicHomeScreenApi
import com.coding.clinic_home_screen_impl.screen.ClinicHomeScreen
import com.coding.clinic_home_screen_impl.screen.ClinicHomeScreenModel
import com.coding.mvi_koin_voyager.provideMviModel
import org.koin.dsl.module

val clinicHomeScreenModule
    get() = module {
        provideMviModel<ClinicHomeScreen> { tag, _ ->
            ClinicHomeScreenModel(
                tag = tag,
                observePatientsUseCase = get(),
                observeAppointmentsUseCase = get(),
                observeMedicalCardsUseCase = get(),
                savePatientUseCase = get(),
                deletePatientUseCase = get(),
                saveAppointmentUseCase = get(),
                deleteAppointmentUseCase = get(),
                saveMedicalCardUseCase = get(),
                deleteMedicalCardUseCase = get(),
                getPatientUseCase = get()
            )
        }
        single<ClinicHomeScreenApi> { ClinicHomeScreenImpl() }
    }
