package org.acme.Reservation.Entity;

import java.time.LocalDateTime;
import java.util.UUID;

import org.acme.Commons.Canal;
import org.acme.Commons.ReservationStatus;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "reserve")
public class Reservation extends PanacheEntityBase {
    @Id
    @GeneratedValue
    public UUID id;

    @Column(name = "id_product", nullable = false)
    public UUID idProduct;

    @Column(nullable = false)
    public Integer quantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public Canal canal;

    @Column(name = "client_name", nullable = false)
    public String clientName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public ReservationStatus status;

    @Column(name = "created_at", updatable = false)
    public LocalDateTime createdAt;

    @Column(name = "expired_at")
    public LocalDateTime expirationDate;

    public String getNombreEnmascarado() {
        if (clientName == null || clientName.length() < 3)
            return "***";
        return clientName.substring(0, 1) + "***" + clientName.substring(clientName.length() - 1);
    }
}
