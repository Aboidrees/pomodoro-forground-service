// Reexport the native module. On web, it will be resolved to ForgroundPersistedNotificationModule.web.ts
// and on native platforms to ForgroundPersistedNotificationModule.ts
export { default } from './ForgroundPersistedNotificationModule';
export { default as ForgroundPersistedNotificationView } from './ForgroundPersistedNotificationView';
export * from  './ForgroundPersistedNotification.types';
