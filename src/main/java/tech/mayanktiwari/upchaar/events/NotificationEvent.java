package tech.mayanktiwari.upchaar.events;

import java.util.Map;
import tech.mayanktiwari.upchaar.notification.NotificationEventType;

public interface NotificationEvent extends AppEvent {
    NotificationEventType getNotificationEventType();
    Map<String, String> getPayload();
}
