package tech.mayanktiwari.upchaar.notification.notifier;

import tech.mayanktiwari.upchaar.notification.NotificationRequest;

public interface Notifier {

    void send(NotificationRequest request);
}
