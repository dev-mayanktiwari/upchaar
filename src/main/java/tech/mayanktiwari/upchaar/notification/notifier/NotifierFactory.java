package tech.mayanktiwari.upchaar.notification.notifier;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotifierFactory {

    private final NotifierRegistry notifierRegistry;

    public Notifier create(String channel) {
        return notifierRegistry.lookup(channel).get();
    }
}
