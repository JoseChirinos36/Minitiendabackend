package org.acme.Reservation.Resource;

import java.util.UUID;

import org.acme.Commons.ReservationStatus;
import org.acme.Reservation.Dto.CreateReservationDto;
import org.acme.Reservation.Services.ReservationServices;

import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/Reservation")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReservationResource {

    ReservationServices services;

    public ReservationResource(ReservationServices reservationServices) {
        this.services = reservationServices;
    }

    @POST
    public Response createReservation(@Valid CreateReservationDto dto) {
        return Response
                .status(Response.Status.CREATED)
                .entity(services.createReservation(dto))
                .build();
    }

    @PUT
    @Path("/{id}/cancelar")
    public Response cancelReservation(@Valid @PathParam("id") UUID idReservation) {
        return Response
                .ok(services.cancelReservation(idReservation))
                .build();
    }

    @GET
    public Response getReservationsHistory(
            @QueryParam("startDate") String starDate,
            @QueryParam("endDate") String endDate,
            @QueryParam("status") ReservationStatus status,
            @QueryParam("text") String text,
            @DefaultValue("0") @QueryParam("page") int page,
            @DefaultValue("10") @QueryParam("size") int size) {

        return Response
                .ok(services.getReservationsHistory(
                        starDate,
                        endDate,
                        status,
                        text,
                        page,
                        size))
                .build();
    }
}
