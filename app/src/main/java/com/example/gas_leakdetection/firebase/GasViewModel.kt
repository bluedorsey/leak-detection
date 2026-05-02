package com.example.gas_leakdetection.firebase

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.lifecycle.AndroidViewModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class GasViewModel(application: Application) : AndroidViewModel(application) {

    private val database = FirebaseDatabase.getInstance().getReference("device_1")

    private val _deviceData = MutableStateFlow(DeviceData())
    val deviceData: StateFlow<DeviceData> = _deviceData.asStateFlow()

    // Alert toggles (could also be saved in SharedPreferences or Firebase)
    var soundAlertEnabled = true
    var notificationAlertEnabled = true

    private var hasAlertedForHighGas = false

    init {
        createNotificationChannel()
        observeDatabase()
    }

    private fun observeDatabase() {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val data = snapshot.getValue(DeviceData::class.java)
                if (data != null) {
                    _deviceData.value = data
                    checkAndTriggerAlert(data.gasValue)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                // Handle error
            }
        })
    }

    fun toggleLockStatus(isLocked: Boolean) {
        val newStatus = if (isLocked) "locked" else "unlocked"
        database.child("status").setValue(newStatus)
    }

    private fun checkAndTriggerAlert(gasValue: Int) {
        val threshold = 1000
        if (gasValue > threshold) {
            if (!hasAlertedForHighGas) {
                hasAlertedForHighGas = true
                triggerAlert()
            }
        } else {
            hasAlertedForHighGas = false // Reset when safe
        }
    }

    private fun triggerAlert() {
        val context = getApplication<Application>()

        if (notificationAlertEnabled || soundAlertEnabled) {
            val builder = NotificationCompat.Builder(context, "GAS_ALERT_CHANNEL")
                .setSmallIcon(android.R.drawable.ic_dialog_alert)
                .setContentTitle("Gas Alert!")
                .setContentText("Gas value has exceeded the safe threshold!")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)

            if (soundAlertEnabled) {
                val alarmSound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
                builder.setSound(alarmSound)
            }

            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            if (notificationAlertEnabled) {
                notificationManager.notify(101, builder.build())
            }
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Gas Alerts"
            val descriptionText = "Notifications for high gas levels"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel("GAS_ALERT_CHANNEL", name, importance).apply {
                description = descriptionText
            }
            val notificationManager = getApplication<Application>().getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
}
