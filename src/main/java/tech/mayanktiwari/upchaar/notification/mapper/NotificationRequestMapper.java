package tech.mayanktiwari.upchaar.notification.mapper;

import tech.mayanktiwari.upchaar.events.NotificationEvent;
import tech.mayanktiwari.upchaar.notification.NotificationEventType;
import tech.mayanktiwari.upchaar.notification.NotificationRequest;

public interface NotificationRequestMapper {

    NotificationEventType supports();

    NotificationRequest toRequest(NotificationEvent event);

}
