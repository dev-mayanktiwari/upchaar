package tech.mayanktiwari.upchaar.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import tech.mayanktiwari.upchaar.events.NotificationEvent;
import tech.mayanktiwari.upchaar.notification.mapper.NotificationRequestMapper;
import tech.mayanktiwari.upchaar.notification.mapper.NotificationRequestMapperRegistry;

@Component
@RequiredArgsConstructor
public class NotificationEventHandler {

    private final NotificationRequestMapperRegistry registry;
    private final NotificationService notificationService;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handle(NotificationEvent event) {
        NotificationRequestMapper mapper = registry.get(event.getNotificationEventType());

        NotificationRequest request = mapper.toRequest(event);

        notificationService.sendNotification(request);
    }
}
