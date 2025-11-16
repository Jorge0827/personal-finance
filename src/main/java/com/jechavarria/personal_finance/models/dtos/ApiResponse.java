package com.jechavarria.personal_finance.models.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * ApiResponse - Estructura estándar para todas las respuestas de la API
 * 
 * Campos:
 * - success: Indica si la operación fue exitosa (útil para el frontend)
 * - message: Mensaje descriptivo de la operación (útil para feedback al usuario)
 * - data: Contiene los datos de la respuesta (NECESARIO - información principal)
 * - timestamp: Fecha y hora de la respuesta (útil para debugging y logging)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Standard API response wrapper")
public class ApiResponse<T> {
    // Útil para el frontend saber si la operación fue exitosa
    @Schema(description = "Indicates if the operation was successful")
    private boolean success;
    
    // Mensaje descriptivo para el usuario
    @Schema(description = "Descriptive message for the user")
    private String message;
    
    // NECESARIO: Contiene los datos reales de la respuesta
    @Schema(description = "Response data")
    private T data;
    
    // Útil para debugging, logging y auditoría
    @Schema(description = "Response timestamp")
    private LocalDateTime timestamp;

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message("Operación exitosa")
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
}

