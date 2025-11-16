package com.jechavarria.personal_finance.models.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryRequest {

    @NotBlank(message = "El nombre de la categoría es requerido")
    @Size(max = 100, message = "El nombre de la categoría no debe exceder 100 caracteres")
    private String name;

    @Size(max = 500, message = "La descripción no debe exceder 500 caracteres")
    private String description;
}

