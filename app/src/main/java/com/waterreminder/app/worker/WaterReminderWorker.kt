package com.waterreminder.app.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.hilt.work.HiltWorker
import androidx.work.*
import com.waterreminder.app.R
import com.waterreminder.app.domain.repository.SettingsRepository
import com.waterreminder.app.domain.repository.WaterRepository
import com.waterreminder.app.presentation.MainActivity
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first
import java.util.concurrent.TimeUnit

const val CHANNEL_ID = "water_reminder_channel"
const val NOTIFICATION_ID = 1001

@HiltWorker
class WaterReminderWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val waterRepository: WaterRepository,
    private val settingsRepository: SettingsRepository
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val settings = settingsRepository.getSettings()
        if (!settings.reminderEnabled) return Result.success()

        val totalMl = waterRepository.getTodayTotalMl().first()
        val remaining = settings.dailyGoalMl - totalMl
        val message = if (remaining > 0)
            "Bạn còn ${remaining}ml để đạt mục tiêu hôm nay 💧"
        else
            "Xuất sắc! Bạn đã đạt mục tiêu uống nước hôm nay! 🎉"

        showNotification(applicationContext, message)
        return Result.success()
    }

    private fun showNotification(context: Context, message: String) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channel = NotificationChannel(
            CHANNEL_ID, "Water Reminder", NotificationManager.IMPORTANCE_DEFAULT
        ).apply { description = "Nhắc nhở uống nước hàng ngày" }
        manager.createNotificationChannel(channel)

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(
            context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_water_drop)
            .setContentTitle("💧 Đến giờ uống nước rồi!")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()
        manager.notify(NOTIFICATION_ID, notification)
    }
}

object ReminderScheduler {
    fun schedule(context: Context, intervalHours: Int) {
        val request = PeriodicWorkRequestBuilder<WaterReminderWorker>(
            intervalHours.toLong(), TimeUnit.HOURS
        )
            .setConstraints(Constraints.Builder().build())
            .addTag("water_reminder")
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "water_reminder",
            ExistingPeriodicWorkPolicy.UPDATE,
            request
        )
    }

    fun cancel(context: Context) {
        WorkManager.getInstance(context).cancelUniqueWork("water_reminder")
    }
}

