package tech.mayanktiwari.upchaar.service.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.mayanktiwari.upchaar.service.notification.sender.INotificationSender;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements INotificationService {

    private final INotificationSender notificationSender;

    @Override
    public void send(NotificationRequest request) {
        notificationSender.sendNotification(request);
    }
}

