package org.acme.Commons;

public class MessageStatic {

        public static final String ERROR_PRODUCT_EXISTS = "El producto que intenta crear ya existe";
        public static final String ERROR_PRODUCT_NOT_FOUND = "Producto no encontrado";
        public static final String ERROR_INSUFFICIENT_STOCK = "Stock insuficiente para realizar la reserva";
        public static final String ERROR_RESERVATION_NOT_FOUND = "La reserva con ID  %s no existe.";
        public static final String ERROR_INVALID_RESERVATION_STATE = "La reserva no se puede cancelar porque actualmente está: %s";
        public static final String INTERNAL_ERROR = "Ocurrió un error inesperado procesando la solicitud.";

        public static final String RESERVATION_CREATED ="AUDIT - Reserva CREADA | ID: %s | Producto: %s | Cliente: %s | Cantidad: %d";
        public static final String RESERVATION_CANCELED ="AUDIT - Reserva CANCELADA | ID: %s | Stock devuelto al producto: %s";
        public static final String RESERVATION_EXPIRED_AUTOMATIC = "AUDIT - Reserva %s expirada automáticamente. Stock liberado para producto: %s";
}
