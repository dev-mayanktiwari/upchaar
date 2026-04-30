package tech.mayanktiwari.upchaar.events;

import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.EMAIL;
import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.NAME;

import java.util.Map;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.FieldDefaults;
import tech.mayanktiwari.upchaar.notification.NotificationEventType;

@Getter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRegisteredEvent implements NotificationEvent {

    String userId;
    String email;
    String name;

    @Override
    public NotificationEventType getNotificationEventType() {
        return NotificationEventType.USER_REGISTERED;
    }

    @Override
    public Map<String, String> getPayload() {
        return Map.of(EMAIL, email, NAME, name);
    }
}
