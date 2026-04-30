package tech.mayanktiwari.upchaar.notification.mapper;

import java.util.Map;
import org.springframework.stereotype.Component;
import tech.mayanktiwari.upchaar.events.NotificationEvent;
import tech.mayanktiwari.upchaar.notification.NotificationChannel;
import tech.mayanktiwari.upchaar.notification.NotificationEventType;
import tech.mayanktiwari.upchaar.notification.NotificationRequest;

@Component
public class UserRegisteredMapper implements NotificationRequestMapper {

    @Override
    public NotificationEventType supports() {
        return NotificationEventType.USER_REGISTERED;
    }

    @Override
    public NotificationRequest toRequest(NotificationEvent event) {
        Map<String, String> p = event.getPayload();
        return NotificationRequest.builder()
            .recipient(p.get("email"))
            .channel(NotificationChannel.EMAIL)
            .event(NotificationEventType.USER_REGISTERED)
            .data(Map.of("name", p.get("name")))
            .build();
    }
}
