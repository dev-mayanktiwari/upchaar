package tech.mayanktiwari.upchaar.service.notification;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum NotificationEvent {

    USER_REGISTERED("welcome to upchaar", "welcome");

    private final String subject;
    private final String template;
}
