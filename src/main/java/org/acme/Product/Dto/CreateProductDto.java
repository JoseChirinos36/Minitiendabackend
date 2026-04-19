package org.acme.Product.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record CreateProductDto(
    @NotEmpty(message = "El codigo de producto es obligatorio")
    String codeProduct,
    @NotEmpty(message = "El nombre de producto es obligatorio")
    String nameProduct,
    @NotNull(message ="El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    Integer stockTotal
) {

}
