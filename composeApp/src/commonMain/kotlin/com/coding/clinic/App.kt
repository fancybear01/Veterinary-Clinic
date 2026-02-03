package com.coding.clinic

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.Navigator
import com.coding.clinic_home_screen_api.ClinicHomeScreenApi
import org.koin.compose.koinInject

@Composable
fun ClinicApp() {
    val clinicHomeScreenApi = koinInject<ClinicHomeScreenApi>()
    MaterialTheme {
        Navigator(screen = clinicHomeScreenApi.clinicHomeScreen())
    }
}
