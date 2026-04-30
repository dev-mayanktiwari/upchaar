package tech.mayanktiwari.upchaar.common.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ManagerException extends RuntimeException {

    private final HttpStatus status;
    private final int errorCode;
    private final String error;

    public ManagerException(HttpStatus status, String message, String error, int errorCode) {
        super(message);
        this.status = status;
        this.error = error;
        this.errorCode = errorCode;
    }

    public ManagerException(HttpStatus status, String message, String error, int errorCode, Throwable cause) {
        super(message, cause);
        this.status = status;
        this.error = error;
        this.errorCode = errorCode;
    }
}
