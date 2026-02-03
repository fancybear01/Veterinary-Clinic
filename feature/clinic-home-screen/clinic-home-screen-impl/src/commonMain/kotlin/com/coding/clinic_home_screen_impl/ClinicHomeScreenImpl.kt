package com.coding.clinic_home_screen_impl

import cafe.adriel.voyager.core.screen.Screen
import com.coding.clinic_home_screen_api.ClinicHomeScreenApi
import com.coding.clinic_home_screen_impl.screen.ClinicHomeScreen

internal class ClinicHomeScreenImpl : ClinicHomeScreenApi {
    override fun clinicHomeScreen(): Screen = ClinicHomeScreen()
}
