import { NativeModule, requireNativeModule } from 'expo';

declare class PomodoroForegroundServiceModule extends NativeModule {
  startService(): Promise<void>;
  stopService(): Promise<void>;
  updateNotification(timeRemaining: number, isWorkMode: boolean): Promise<void>;
}

let nativeModule: PomodoroForegroundServiceModule | null = null;

try {
  nativeModule = requireNativeModule('PomodoroForegroundService');
} catch (e) {
  console.warn('PomodoroForegroundService native module not available');
}

/**
 * Pomodoro Foreground Service - Android persistent notification for timer
 * Shows cycle type (Work/Break) and remaining time in sticky notification
 */
export class PomodoroForegroundService {
  /**
   * Start the foreground service and show notification
   */
  static async startService(): Promise<void> {
    if (!nativeModule) return;
    await nativeModule.startService();
  }

  /**
   * Stop the foreground service and hide notification
   */
  static async stopService(): Promise<void> {
    if (!nativeModule) return;
    await nativeModule.stopService();
  }

  /**
   * Update the notification with current timer info
   * @param timeRemaining - milliseconds remaining
   * @param isWorkMode - true for work session, false for break
   */
  static async updateNotification(timeRemaining: number, isWorkMode: boolean): Promise<void> {
    if (!nativeModule) return;
    await nativeModule.updateNotification(timeRemaining, isWorkMode);
  }
}

export default PomodoroForegroundService;
