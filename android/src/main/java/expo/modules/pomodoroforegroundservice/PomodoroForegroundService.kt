package expo.modules.pomodoroforegroundservice

import android.app.Service
import android.app.Notification
import android.app.NotificationManager
import android.app.NotificationChannel
import android.app.PendingIntent
import android.content.Intent
import android.content.Context
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat

/**
 * Foreground Service for maintaining Pomodoro timer in background
 * Shows a persistent sticky notification with current time remaining
 */
class PomodoroForegroundService : Service() {
    
    companion object {
        const val CHANNEL_ID = "pomodoro_timer_channel"
        const val NOTIFICATION_ID = 1
        const val ACTION_START = "START_SERVICE"
        const val ACTION_STOP = "STOP_SERVICE"
        const val ACTION_UPDATE = "UPDATE_TIMER"
        const val EXTRA_TIME_REMAINING = "time_remaining"
        const val EXTRA_IS_WORK_MODE = "is_work_mode"
    }

    private var notificationManager: NotificationManager? = null

    override fun onCreate() {
        super.onCreate()
        notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        intent?.let {
            when (it.action) {
                ACTION_START -> startForegroundNotification("Starting...", 0, true)
                ACTION_UPDATE -> {
                    val timeRemaining = it.getLongExtra(EXTRA_TIME_REMAINING, 0)
                    val isWorkMode = it.getBooleanExtra(EXTRA_IS_WORK_MODE, true)
                    updateNotification(timeRemaining, isWorkMode)
                }
                ACTION_STOP -> {
                    stopForeground(STOP_FOREGROUND_REMOVE)
                    stopSelf()
                    return START_NOT_STICKY
                }
            }
        }
        return START_STICKY
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Pomodoro Timer",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Shows current Pomodoro timer status"
                setShowBadge(true)
                enableVibration(false)
                setSound(null, null)
                enableLights(false)
            }
            notificationManager?.createNotificationChannel(channel)
        }
    }

    private fun startForegroundNotification(title: String, timeRemaining: Long, isWorkMode: Boolean) {
        val notification = buildNotification(title, timeRemaining, isWorkMode)
        startForeground(NOTIFICATION_ID, notification)
    }

    fun updateNotification(timeRemaining: Long, isWorkMode: Boolean) {
        val title = formatTimeRemaining(timeRemaining)
        val notification = buildNotification(title, timeRemaining, isWorkMode)
        notificationManager?.notify(NOTIFICATION_ID, notification)
    }

    private fun buildNotification(title: String, timeRemaining: Long, isWorkMode: Boolean): Notification {
        val intent = Intent(this, getMainActivityClass()).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Format notification content
        val cycleType = if (isWorkMode) "🎯 Work" else "☕ Break"
        val timeFormatted = formatTimeRemaining(timeRemaining)
        val notificationTitle = "$cycleType · $timeFormatted"
        val notificationContent = if (isWorkMode) "Focus & Complete" else "Rest & Recover"
        
        val icon = android.R.drawable.ic_media_play

        val builder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(notificationTitle)
            .setContentText(notificationContent)
            .setSmallIcon(icon)
            .setContentIntent(pendingIntent)
            .setOngoing(true)  // Makes it sticky - cannot be swiped away
            .setAutoCancel(false)  // Don't auto-cancel when tapped
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)  // Higher priority for visibility
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)  // Show on lock screen
            .setShowWhen(false)
            .setCategory(NotificationCompat.CATEGORY_PROGRESS)
            .setProgress(100, 0, true)  // Show indeterminate progress
            .setVibrate(longArrayOf(0))  // Silent (0ms vibration)
            .setSound(null)  // No sound
            .setStyle(NotificationCompat.BigTextStyle()
                .bigText("$cycleType\nTime: $timeFormatted\n$notificationContent"))

        // Android 12+ - Set foreground service behavior for immediate notification
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            builder.setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)
        }

        return builder.build()
    }

    private fun formatTimeRemaining(milliseconds: Long): String {
        val seconds = milliseconds / 1000
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60
        val secs = seconds % 60

        return if (hours > 0) {
            String.format("%02d:%02d:%02d", hours, minutes, secs)
        } else {
            String.format("%02d:%02d", minutes, secs)
        }
    }

    private fun getMainActivityClass(): Class<*> {
        return try {
            Class.forName("${packageName}.MainActivity")
        } catch (e: ClassNotFoundException) {
            // Fallback - try to get from package name context
            this.javaClass
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        super.onDestroy()
        stopForeground(STOP_FOREGROUND_REMOVE)
    }
}
