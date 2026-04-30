package tech.mayanktiwari.upchaar.notification.mapper;

import static tech.mayanktiwari.upchaar.common.exception.Error.record_not_found;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;
import tech.mayanktiwari.upchaar.notification.NotificationEventType;

@Component
public class NotificationRequestMapperRegistry {

  private final Map<NotificationEventType, NotificationRequestMapper> MAP;

  public NotificationRequestMapperRegistry(
    List<NotificationRequestMapper> mappers
  ) {
    this.MAP = mappers
      .stream()
      .collect(
        Collectors.toMap(
          NotificationRequestMapper::supports,
          Function.identity()
        )
      );
  }

  public NotificationRequestMapper get(NotificationEventType type) {
    return Optional.ofNullable(MAP.get(type)).orElseThrow(
      () -> record_not_found.build("NOTIFICATION_REQUEST_MAPPER", type.name())
    );
  }
}
