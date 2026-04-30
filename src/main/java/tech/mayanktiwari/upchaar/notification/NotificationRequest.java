package tech.mayanktiwari.upchaar.notification;

import java.util.Map;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class NotificationRequest {

    String recipient;
    NotificationEventType event;
    NotificationChannel channel;
    Map<String, Object> data;
}
