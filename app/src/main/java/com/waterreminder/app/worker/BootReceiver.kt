package com.waterreminder.app.worker

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.waterreminder.app.data.repository.SettingsRepositoryImpl
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            // Re-schedule reminder after device reboot
            CoroutineScope(Dispatchers.IO).launch {
                val settingsRepo = SettingsRepositoryImpl(context)
                val settings = settingsRepo.getSettingsFlow().first()
                if (settings.reminderEnabled) {
                    ReminderScheduler.schedule(context, settings.reminderIntervalHour)
                }
            }
        }
    }
}

