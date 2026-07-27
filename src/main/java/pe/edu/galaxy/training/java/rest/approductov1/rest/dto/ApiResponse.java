package pe.edu.galaxy.training.java.rest.approductov1.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {

    private String code;
    private boolean success;
    private String message;
    private T data;
//    @Builder.Default
//    private LocalDateTime timestamp = LocalDateTime.now();

    public static <T> ApiResponse<T> success(String code, T data, String message) {
        return ApiResponse.<T>builder()
                .code(code)
                .success(true)
                .message(message)
                .data(data)
//                .timestamp(LocalDateTime.now())
                .build();
    }

    // Sobrecarga por defecto que usa "200"
    public static <T> ApiResponse<T> success(T data, String message) {
        return success("200", data, message);
    }

    public static <T> ApiResponse<T> error(String code, String message) {
        return ApiResponse.<T>builder()
                .code(code)
                .success(false)
                .message(message)
                .data(null)
//                .timestamp(LocalDateTime.now())
                .build();
    }
}