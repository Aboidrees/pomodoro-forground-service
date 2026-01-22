import { NativeModule, requireNativeModule } from 'expo';

import { ForgroundPersistedNotificationModuleEvents } from './ForgroundPersistedNotification.types';

declare class ForgroundPersistedNotificationModule extends NativeModule<ForgroundPersistedNotificationModuleEvents> {
  PI: number;
  hello(): string;
  setValueAsync(value: string): Promise<void>;
}

// This call loads the native module object from the JSI.
export default requireNativeModule<ForgroundPersistedNotificationModule>('ForgroundPersistedNotification');
