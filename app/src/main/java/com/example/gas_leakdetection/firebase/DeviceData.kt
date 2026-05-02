package com.example.gas_leakdetection.firebase

import com.google.firebase.database.PropertyName

data class DeviceData(
    @PropertyName("status") val status: String = "locked",
    @PropertyName("safety") val safety: String = "safe",
    @PropertyName("gas_value") val gasValue: Int = 0,
    @PropertyName("lights") val lights: String = "off",
    @PropertyName("last_updated") val lastUpdated: Long = 0L
)
