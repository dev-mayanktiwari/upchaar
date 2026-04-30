package tech.mayanktiwari.upchaar.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.mayanktiwari.upchaar.notification.notifier.Notifier;
import tech.mayanktiwari.upchaar.notification.notifier.NotifierFactory;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotifierFactory notifierFactory;

    public void sendNotification(NotificationRequest request) {
        Notifier base = notifierFactory.create(request.getChannel().name());
        base.send(request);
    }

}

