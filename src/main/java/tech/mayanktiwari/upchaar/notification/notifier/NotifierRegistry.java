package tech.mayanktiwari.upchaar.notification.notifier;

import static tech.mayanktiwari.upchaar.common.exception.Error.record_not_found;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotifierRegistry {

    public static final Map<String, Supplier<Notifier>> MAP = new HashMap<>();

    public NotifierRegistry(List<Notifier> notifiers) {
        for (Notifier notifier : notifiers) {
            MAP.put(notifier.getClass().getSimpleName(), () -> notifier);
        }
    }

    public Supplier<Notifier> lookup(String name) {
        return Optional.ofNullable(MAP.get(name)).orElseThrow(() ->
            record_not_found.build("notification strategy", name)
        );
    }

    public Set<String> available() {
        return Collections.unmodifiableSet(MAP.keySet());
    }
}
