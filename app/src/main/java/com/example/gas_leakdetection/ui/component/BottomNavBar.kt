package com.example.gas_leakdetection.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.SettingsRemote
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.gas_leakdetection.ui.navigation.Screen
import com.example.gas_leakdetection.ui.theme.BackgroundColor
import com.example.gas_leakdetection.ui.theme.NavGreenPill
import com.example.gas_leakdetection.ui.theme.PrimaryGreen
import com.example.gas_leakdetection.ui.theme.TextGray

@Composable
fun BottomNavBar(navController: NavHostController) {
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(BackgroundColor)
            .padding(vertical = 12.dp, horizontal = 48.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        BottomNavItem(
            title = "Control",
            icon = Icons.Outlined.SettingsRemote,
            isSelected = currentRoute == Screen.Control.route,
            onClick = {
                navController.navigate(Screen.Control.route) {
                    popUpTo(Screen.Control.route) { inclusive = true }
                }
            }
        )
        BottomNavItem(
            title = "Monitor",
            icon = Icons.Outlined.BarChart,
            isSelected = currentRoute == Screen.Monitor.route,
            onClick = {
                navController.navigate(Screen.Monitor.route) {
                    popUpTo(Screen.Control.route) { inclusive = false }
                }
            }
        )
    }
}

@Composable
fun BottomNavItem(
    title: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) NavGreenPill else Color.Transparent
    val contentColor = if (isSelected) PrimaryGreen else TextGray

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(backgroundColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 24.dp, vertical = 8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = contentColor,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = title,
            color = contentColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
