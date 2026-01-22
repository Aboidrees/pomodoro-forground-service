import { registerWebModule, NativeModule } from 'expo';

import { ForgroundPersistedNotificationModuleEvents } from './ForgroundPersistedNotification.types';

class ForgroundPersistedNotificationModule extends NativeModule<ForgroundPersistedNotificationModuleEvents> {
  PI = Math.PI;
  async setValueAsync(value: string): Promise<void> {
    this.emit('onChange', { value });
  }
  hello() {
    return 'Hello world! 👋';
  }
}

export default registerWebModule(ForgroundPersistedNotificationModule, 'ForgroundPersistedNotificationModule');
