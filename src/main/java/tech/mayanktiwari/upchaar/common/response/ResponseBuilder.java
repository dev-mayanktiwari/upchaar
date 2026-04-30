package tech.mayanktiwari.upchaar.common.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseBuilder {

    public static <T> ResponseEntity<GenericApiResponse<T>> buildSuccessResponse(String message, T data) {
        return buildSuccessResponse(message, data, HttpStatus.OK);
    }

    public static <T> ResponseEntity<GenericApiResponse<T>> buildSuccessResponse(
        String message,
        T data,
        HttpStatus status
    ) {
        return ResponseEntity.status(status).body(GenericApiResponse.success(message, data));
    }

    public static <T> ResponseEntity<GenericApiResponse<T>> buildFailureResponse(
        String message,
        String error,
        int errorCode
    ) {
        return buildFailureResponse(message, error, errorCode, HttpStatus.BAD_REQUEST);
    }

    public static <T> ResponseEntity<GenericApiResponse<T>> buildFailureResponse(
        String message,
        String error,
        int errorCode,
        HttpStatus status
    ) {
        return ResponseEntity.status(status).body(GenericApiResponse.error(message, error, errorCode));
    }
}
