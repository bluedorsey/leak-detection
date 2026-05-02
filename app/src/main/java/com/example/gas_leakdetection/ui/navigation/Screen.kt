package com.example.gas_leakdetection.ui.navigation

sealed class Screen(val route: String) {
    object Control : Screen("control")
    object Monitor : Screen("monitor")
}
