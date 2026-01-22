import * as React from 'react';

import { ForgroundPersistedNotificationViewProps } from './ForgroundPersistedNotification.types';

export default function ForgroundPersistedNotificationView(props: ForgroundPersistedNotificationViewProps) {
  return (
    <div>
      <iframe
        style={{ flex: 1 }}
        src={props.url}
        onLoad={() => props.onLoad({ nativeEvent: { url: props.url } })}
      />
    </div>
  );
}
