package com.coding.clinic

import com.coding.modules.appModules
import org.koin.core.context.startKoin

fun startKoinDI() {
    startKoin {
        modules(appModules)
    }
}
