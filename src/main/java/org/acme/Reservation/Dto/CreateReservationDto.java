package org.acme.Reservation.Dto;

import java.math.BigDecimal;
import java.util.UUID;

import org.acme.Commons.Canal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CreateReservationDto(
    @NotNull(message = "El ID del producto es obligatorio")
    UUID productId,

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "Debe reservar al menos 1 unidad")
    @Digits(integer = 10, fraction = 0, message = "No se permiten valores decimales")
    BigDecimal quantity,

    @NotBlank(message = "El nombre del cliente no puede estar vacío")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "El nombre solo puede contener letras y espacios")
    String clientName,

    @NotNull(message = "El canal de atención es obligatorio")
    Canal canal
) {

}
