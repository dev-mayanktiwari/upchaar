package tech.mayanktiwari.upchaar.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GenericApiResponse<T> {

    boolean success;
    String message;
    String error;
    Integer errorCode;
    T data;

    public static <T> GenericApiResponse<T> success(String message, T data) {
        return GenericApiResponse.<T>builder().success(true).message(message).data(data).build();
    }

    public static <T> GenericApiResponse<T> error(String message, String error, int errorCode) {
        return GenericApiResponse.<T>builder()
            .success(false)
            .message(message)
            .error(error)
            .errorCode(errorCode)
            .build();
    }
}
