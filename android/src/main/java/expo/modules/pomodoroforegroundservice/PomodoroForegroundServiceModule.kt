package expo.modules.pomodoroforegroundservice

import android.content.Intent
import android.content.Context
import android.os.Build
import expo.modules.kotlin.modules.Module
import expo.modules.kotlin.modules.ModuleDefinition

/**
 * React Native module for controlling Pomodoro Foreground Service
 */
class PomodoroForegroundServiceModule : Module() {
    override fun definition() = ModuleDefinition {
        Name("PomodoroForegroundService")

        AsyncFunction("startService") {
            val context = appContext.reactContext ?: return@AsyncFunction
            val intent = Intent(context, PomodoroForegroundService::class.java).apply {
                action = PomodoroForegroundService.ACTION_START
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }

        AsyncFunction("stopService") {
            val context = appContext.reactContext ?: return@AsyncFunction
            val intent = Intent(context, PomodoroForegroundService::class.java).apply {
                action = PomodoroForegroundService.ACTION_STOP
            }
            context.startService(intent)
        }

        AsyncFunction("updateNotification") { timeRemaining: Double, isWorkMode: Boolean ->
            val context = appContext.reactContext ?: return@AsyncFunction
            val intent = Intent(context, PomodoroForegroundService::class.java).apply {
                action = PomodoroForegroundService.ACTION_UPDATE
                putExtra(PomodoroForegroundService.EXTRA_TIME_REMAINING, timeRemaining.toLong())
                putExtra(PomodoroForegroundService.EXTRA_IS_WORK_MODE, isWorkMode)
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }
    }
}
