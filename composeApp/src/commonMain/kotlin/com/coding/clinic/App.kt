package com.coding.clinic

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.Navigator
import com.coding.clinic.theme.AppTheme
import com.coding.clinic_home_screen_api.ClinicHomeScreenApi
import org.koin.compose.koinInject

@Composable
fun ClinicApp() {
    val clinicHomeScreenApi = koinInject<ClinicHomeScreenApi>()
    AppTheme {
        Navigator(screen = clinicHomeScreenApi.clinicHomeScreen())
    }
}
