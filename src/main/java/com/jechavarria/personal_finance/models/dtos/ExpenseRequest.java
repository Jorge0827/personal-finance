package com.jechavarria.personal_finance.models.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseRequest {

    @NotNull(message = "El monto es requerido")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor que 0")
    private BigDecimal amount;

    @NotNull(message = "La fecha de gasto es requerida")
    private LocalDate expenseDate;

    @NotNull(message = "El ID de la categoría es requerido")
    private Long categoryId;

    @Size(max = 500, message = "La descripción no debe exceder 500 caracteres")
    private String description;
}

