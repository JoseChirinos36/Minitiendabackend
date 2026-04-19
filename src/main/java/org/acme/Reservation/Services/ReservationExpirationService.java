package org.acme.Reservation.Services;

import java.time.LocalDateTime;
import java.util.List;

import org.acme.Commons.MessageStatic;
import org.acme.Commons.ReservationStatus;
import org.acme.Product.Services.ProductServices;
import org.acme.Reservation.Entity.Reservation;
import org.acme.Reservation.Repository.ReservationRepository;
import org.jboss.logging.Logger;

import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ReservationExpirationService {

    private final ReservationRepository repository;
    private final ProductServices product;
    private static final Logger LOG = Logger.getLogger(ReservationExpirationService.class);
    
    public ReservationExpirationService(ReservationRepository reservationRepository, ProductServices services) {
        this.repository = reservationRepository;
        this.product = services;
    }

    @Scheduled(every = "1m")
    @Transactional
    public void expireOldReservations() {
        LocalDateTime timeLimit = LocalDateTime.now().minusMinutes(30);

        List<Reservation> expired = repository
                .find("status = ?1 and createdAt < ?2",
                 ReservationStatus.Activate,
                  timeLimit)
                .list();

        for(Reservation res: expired){
            res.status = ReservationStatus.Expired;
            product.releaseStock(res.idProduct, res.quantity);
            LOG.infof(MessageStatic.RESERVATION_EXPIRED_AUTOMATIC, res.id,res.idProduct);
        }

    }
}
