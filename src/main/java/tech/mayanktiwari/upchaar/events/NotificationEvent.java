package tech.mayanktiwari.upchaar.events;

import tech.mayanktiwari.upchaar.notification.NotificationEventType;

import java.util.Map;

public interface NotificationEvent extends AppEvent {

    NotificationEventType getNotificationEventType();
    Map<String, String> getPayload();

}
