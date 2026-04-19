package org.acme.Reservation.Repository;

import org.acme.Commons.ReservationStatus;
import org.acme.Reservation.Entity.Reservation;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;

import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@ApplicationScoped
public class ReservationRepository implements PanacheRepositoryBase<Reservation, UUID> {

    public PanacheQuery<Reservation> findFiltered(LocalDateTime startDate,
            LocalDateTime endDate, ReservationStatus status, String freeText) {

        StringBuilder query = new StringBuilder("1=1");
        Map<String, Object> params = new HashMap<>();

        if (startDate != null) {
            query.append(" AND createdAt >= :startDate");
            params.put("startDate", startDate);
        }
                
        if (endDate != null) {
            query.append(" AND createdAt <= :endDate");
            params.put("endDate", endDate);
        }

        if (status != null) {
            query.append(" AND status = :status");
            params.put("status", status);
        }
        
        if (freeText != null && !freeText.trim().isEmpty()) {
            query.append(" AND LOWER(clientName) LIKE :freeText");            
            params.put("freeText", "%" + freeText.trim().toLowerCase() + "%"); 
        }

        query.append(" ORDER BY createdAt DESC, id ASC");
        
        return find(query.toString(), params);
    }
}
