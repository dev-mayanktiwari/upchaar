package tech.mayanktiwari.upchaar.notification;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum NotificationEventType {

    USER_REGISTERED("welcome to upchaar", "welcome");

    private final String subject;
    private final String template;
}
