package tech.mayanktiwari.upchaar.service.notification;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.Map;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class NotificationRequest {

    String recipient;
    NotificationEvent event;
    Map<String, Object> data;

}
