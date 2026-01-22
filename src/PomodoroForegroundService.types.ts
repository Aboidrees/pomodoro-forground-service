/**
 * Type definitions for Pomodoro Foreground Service
 */

export interface ForegroundServiceConfig {
  channelId?: string;
  notificationId?: number;
}

export interface PomodoroForegroundServiceType {
  startService(): Promise<void>;
  stopService(): Promise<void>;
  updateNotification(timeRemaining: number, isWorkMode: boolean): Promise<void>;
}
