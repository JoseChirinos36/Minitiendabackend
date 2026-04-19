package org.acme.Reservation.Dto;

import java.time.LocalDateTime;
import java.util.UUID;

import org.acme.Commons.Canal;
import org.acme.Commons.ReservationStatus;

public record ReservationDto(
    UUID id,
    String clientName,
    ReservationStatus status,
    Integer quantity,
    UUID codeProduct,
    LocalDateTime createdAt,
    LocalDateTime expiredAt,
    Canal channel
) {

}
