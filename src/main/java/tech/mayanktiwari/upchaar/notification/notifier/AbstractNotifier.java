package tech.mayanktiwari.upchaar.notification.notifier;

import java.util.Objects;
import lombok.extern.slf4j.Slf4j;
import tech.mayanktiwari.upchaar.notification.NotificationRequest;

@Slf4j
public abstract class AbstractNotifier implements Notifier {

    @Override
    public final void send(NotificationRequest request) {
        if (!validate(request.getRecipient())) {
            log.error("[SKIP] invalid ::: {}", request.getRecipient());
            return;
        }

        String formatted = format(request);
        dispatch(request, formatted);

        log(request.getRecipient());
    }

    protected boolean validate(String to) {
        return Objects.nonNull(to) && !to.isBlank();
    }

    protected abstract String format(NotificationRequest request);

    protected abstract void dispatch(NotificationRequest request, String formatted);

    protected void log(String to) {
        log.info("[NOTIFICATION] notifier ::: {} recipient ::: {}", getClass().getSimpleName(), to);
    }
}
