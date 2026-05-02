package com.example.gas_leakdetection.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.gas_leakdetection.firebase.GasViewModel
import com.example.gas_leakdetection.ui.screens.ControlScreen
import com.example.gas_leakdetection.ui.screens.MonitorScreen

@Composable
fun NavGraph(navController: NavHostController, gasViewModel: GasViewModel) {
    NavHost(
        navController = navController,
        startDestination = Screen.Control.route
    ) {
        composable(route = Screen.Control.route) {
            ControlScreen(gasViewModel = gasViewModel)
        }
        composable(route = Screen.Monitor.route) {
            MonitorScreen(gasViewModel = gasViewModel)
        }
    }
}
