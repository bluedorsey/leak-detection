package com.example.gas_leakdetection

import android.os.Build
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.gas_leakdetection.firebase.GasViewModel
import com.example.gas_leakdetection.ui.component.BottomNavBar
import com.example.gas_leakdetection.ui.component.TopBar
import com.example.gas_leakdetection.ui.navigation.NavGraph
import com.example.gas_leakdetection.ui.theme.Gas_leakdetectionTheme

class MainActivity : FragmentActivity() {

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        // Handle permission outcome if needed
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }

        enableEdgeToEdge()
        setContent {
            Gas_leakdetectionTheme {
                val navController = rememberNavController()
                val gasViewModel: GasViewModel = viewModel()
                Scaffold(
                    topBar = { TopBar() },
                    bottomBar = { BottomNavBar(navController = navController) }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        NavGraph(navController = navController, gasViewModel = gasViewModel)
                    }
                }
            }
        }
    }
}