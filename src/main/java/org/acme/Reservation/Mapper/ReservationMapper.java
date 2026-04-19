package org.acme.Reservation.Mapper;

import java.time.LocalDateTime;

import org.acme.Commons.ReservationStatus;
import org.acme.Reservation.Dto.CreateReservationDto;
import org.acme.Reservation.Dto.ReservationDto;
import org.acme.Reservation.Entity.Reservation;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ReservationMapper {
    public Reservation toEntity(CreateReservationDto dto){

        LocalDateTime createdAt = LocalDateTime.now();
        int quantity = dto.quantity().intValue();
        Reservation reservation = new Reservation();

            reservation.canal = dto.canal();
            reservation.quantity = quantity;
            reservation.idProduct = dto.productId();
            reservation.createdAt = createdAt;
            reservation.expirationDate = createdAt.plusMinutes(30);
            reservation.status = ReservationStatus.Activate;
            if(dto.clientName() != null)
                reservation.clientName = dto.clientName().trim().replaceAll("\\s+", " ");
        return reservation;
    }

    public ReservationDto toDto(Reservation entity){
        return new ReservationDto(
            entity.id,
            entity.getNombreEnmascarado(),
            entity.status,
            entity.quantity,
            entity.idProduct,
            entity.createdAt,
            entity.expirationDate,
            entity.canal);
    }
}
