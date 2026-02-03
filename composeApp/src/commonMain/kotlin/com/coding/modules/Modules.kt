package com.coding.modules

import com.coding.clinic.clinic.di.clinicModule
import com.coding.clinic.database.databaseModule
import com.coding.clinic_home_screen_impl.clinicHomeScreenModule

private val coreModules
    get() = listOf(
        databaseModule,
    )

private val componentsModules
    get() = listOf(
        clinicModule,
    )

private val featureModules
    get() = listOf(
        clinicHomeScreenModule,
    )

val appModules
    get() = listOf(
        coreModules,
        componentsModules,
        featureModules,
    ).flatten()