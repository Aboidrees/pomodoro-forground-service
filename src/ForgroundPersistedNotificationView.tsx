import { requireNativeView } from 'expo';
import * as React from 'react';

import { ForgroundPersistedNotificationViewProps } from './ForgroundPersistedNotification.types';

const NativeView: React.ComponentType<ForgroundPersistedNotificationViewProps> =
  requireNativeView('ForgroundPersistedNotification');

export default function ForgroundPersistedNotificationView(props: ForgroundPersistedNotificationViewProps) {
  return <NativeView {...props} />;
}
