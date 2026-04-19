package org.acme.Exceptions;

import java.util.Map;

import org.acme.Commons.ErrorDetailDto;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

import jakarta.ws.rs.core.Response;


public class GlobalExceptionHandler {

    @ServerExceptionMapper
    public Response handlerDuplicateExceptions(DuplicateException ex){
        var errorHandler = Map.of(
            "status", 409,
            "error", "Conflict",
            "message", ex.getMessage()
        );
        return Response
        .status(Response.Status.CONFLICT)
        .entity(errorHandler)
        .build();
    }
    @ServerExceptionMapper
    public Response handlerInvalidReservationStateExceptions(InvalidReservationStateException ex){
        var errorHandler = Map.of(
            "status", 409,
            "error", "Conflict",
            "message", ex.getMessage()
        );
        return Response
        .status(Response.Status.CONFLICT)
        .entity(errorHandler)
        .build();
    }
    @ServerExceptionMapper
    public Response handlerInsuficientStockExceptions(InsuficientStockException ex){
        var errorHandler = Map.of(
                "status", 409,
                "error", "Conflict",
                "message", ex.getMessage()
        );
        return Response
                .status(Response.Status.CONFLICT)
                .entity(errorHandler)
                .build();
    }

    @ServerExceptionMapper
    public Response handlerNotFoundExceptions(NotFoundException ex){
        var errorHandler = Map.of(
            "status", 404,
            "error", "NotFound",
            "message", ex.getMessage()
        );
        return Response
        .status(Response.Status.NOT_FOUND)
        .entity(errorHandler)
        .build();
    }    

    @ServerExceptionMapper
    public Response handleGenericException(Exception ex) {
    
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(new ErrorDetailDto(500, "Internal Server Error",ex.getMessage()))
                .build();
    }    
}
