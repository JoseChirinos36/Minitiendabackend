package org.acme.Reservation.Services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.acme.Commons.MessageStatic;
import org.acme.Commons.PageDto;
import org.acme.Commons.ReservationStatus;
import org.acme.Exceptions.InvalidReservationStateException;
import org.acme.Exceptions.NotFoundException;
import org.acme.Product.Services.ProductServices;
import org.acme.Reservation.Dto.CreateReservationDto;
import org.acme.Reservation.Dto.ReservationDto;
import org.acme.Reservation.Entity.Reservation;
import org.acme.Reservation.Mapper.ReservationMapper;
import org.acme.Reservation.Repository.ReservationRepository;
import org.jboss.logging.Logger;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ReservationServices {

    private final ReservationRepository repository;
    private final ReservationMapper mapper;
    private final ProductServices productServices;
    private static final Logger log = Logger.getLogger(ReservationServices.class);
    public ReservationServices(ReservationRepository reservationRepository,
            ReservationMapper reservationMapper,
            ProductServices Services) {
        this.repository = reservationRepository;
        this.mapper = reservationMapper;
        this.productServices = Services;
    }

    @Transactional
    public ReservationDto createReservation(CreateReservationDto dto) {
        int quantity = dto.quantity().intValue();
        productServices.blockStock(dto.productId(), quantity);

        Reservation reservation = mapper.toEntity(dto);
        repository.persist(reservation);

        log.infof(MessageStatic.RESERVATION_CREATED,reservation.id, reservation.idProduct, reservation.clientName, reservation.quantity);

        return mapper.toDto(reservation);
    }

    @Transactional
    public ReservationDto cancelReservation(UUID idReservation) {

        Reservation reservation = repository.findByIdOptional(idReservation)
                .orElseThrow(() -> new NotFoundException(
                        MessageStatic.ERROR_RESERVATION_NOT_FOUND.formatted(idReservation)));

        if (reservation.status != ReservationStatus.Activate) {
            throw new InvalidReservationStateException(
                    MessageStatic.ERROR_INVALID_RESERVATION_STATE.formatted(reservation.status));
        }

        reservation.status = ReservationStatus.Canceled;
        repository.persist(reservation);

        productServices.releaseStock(reservation.idProduct, reservation.quantity);

        log.infof(MessageStatic.RESERVATION_CANCELED,reservation.id, reservation.idProduct);

        return mapper.toDto(reservation);

    }

    public PageDto<ReservationDto> getReservationsHistory(
            String startDateStr, String endDateStr,
            ReservationStatus status, String freeText,
        int pageIndex, int pageSize) {

        LocalDateTime startDate = startDateStr != null ? LocalDateTime.parse(startDateStr) : null;
        LocalDateTime endDate = endDateStr != null ? LocalDateTime.parse(endDateStr) : null; 

        PanacheQuery<Reservation> reservations = repository
                .findFiltered(startDate, endDate, status, freeText);
            
            reservations.page(pageIndex,pageSize);

      List<ReservationDto> reservationDtos = reservations
        .list()
        .stream()
        .map(mapper::toDto)
        .toList();


        return new PageDto<>(
            reservationDtos,
            pageIndex,
            pageSize,
            reservations.count(),
            reservations.pageCount()
        );
    }
}
