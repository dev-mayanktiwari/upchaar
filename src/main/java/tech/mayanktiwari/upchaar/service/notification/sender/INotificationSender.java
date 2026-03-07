package tech.mayanktiwari.upchaar.service.notification.sender;

import tech.mayanktiwari.upchaar.service.notification.NotificationRequest;

public interface INotificationSender {

    void sendNotification(NotificationRequest request);

}
