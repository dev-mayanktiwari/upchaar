package tech.mayanktiwari.upchaar.common.exception;

import java.util.Objects;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tech.mayanktiwari.upchaar.common.response.GenericApiResponse;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ManagerException.class)
  public ResponseEntity<GenericApiResponse<Void>> handleManagerException(
    ManagerException ex
  ) {
    log.error("encountered manager exception ::: ", ex);
    return ResponseEntity.status(ex.getStatus()).body(
      GenericApiResponse.error(
        ex.getMessage(),
        ex.getError(),
        ex.getErrorCode()
      )
    );
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<GenericApiResponse<Void>> handleValidationException(
    MethodArgumentNotValidException ex
  ) {
    String message = Objects.requireNonNull(
      ex.getBindingResult().getFieldError()
    ).getDefaultMessage();

    return ResponseEntity.badRequest()
      .body(GenericApiResponse.error(message, "VALIDATION_ERROR", 4000));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<GenericApiResponse<Void>> handleUnhandledException(
    Exception ex
  ) {
    log.error("Unhandled exception occurred", ex);

    return ResponseEntity.internalServerError()
      .body(
        GenericApiResponse.error(
          "something went wrong",
          "INTERNAL_SERVER_ERROR",
          5000
        )
      );
  }
}
