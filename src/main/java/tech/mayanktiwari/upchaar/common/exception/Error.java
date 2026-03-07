package tech.mayanktiwari.upchaar.common.exception;

import java.text.MessageFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum Error {
  record_not_found(
    HttpStatus.NOT_FOUND,
    1001,
    "record ::: {0} not found with identifier ::: {1}"
  ),
  record_already_exist(
          HttpStatus.CONFLICT,
          1002,
          "record ::: {0} already exist with identifier ::: {1}"
  ),
  failed(
          HttpStatus.INTERNAL_SERVER_ERROR,
          1003,
          "task ::: {0} processing failed due to ::: {1}"
  );

  private final HttpStatus status;
  private final int errorCode;
  private final String message;

  public ManagerException build(Object... params) {
    String formattedMessage = MessageFormat.format(this.message, params);

    return new ManagerException(
      this.status,
      formattedMessage,
      this.name(),
      this.errorCode
    );
  }

  public ManagerException buildWithCause(Throwable cause, Object... params) {
    String formattedMessage = MessageFormat.format(this.message, params);

    return new ManagerException(
      this.status,
      formattedMessage,
      this.name(),
      this.errorCode,
      cause
    );
  }
}
