package org.acme.Reservation.Resouce;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.*;

@QuarkusTest
public class ReservationResourceTest {
    @Test
    @DisplayName("Debe crear una reserva exitosamente cuando los datos son válidos")
    public void testCreateReservationSuccess() {
        String validJson = """
                              {
                "productId": "123e4567-e89b-12d3-a456-426614174000",
                "quantity": 2,
                "clientName": "Jose Perez",
                "canal": "WEB"
                              }
                              """;

        // WHEN (Acción) & THEN (Verificación)
        given()
                .contentType(ContentType.JSON)
                .body(validJson)
                .when()
                .post("/api/Reservation")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("status", is("Activate"))
                .body("clientName", is("J***z"));
    }

    @Test
    @DisplayName("Flujo Crítico: Bloquear reserva con cantidad inválida (Decimales)")
    public void testValidationDecimalQuantity() {
        // Este test prueba tu cambio de BigDecimal y @Digits
        String invalidJson = """
                {
                    "idProduct": "550e8400-e29b-41d4-a716-446655440000",
                    "clientName": "Intento Fallido",
                    "quantity": 10.5
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/Reservation")
                .then()
                .statusCode(400);
    }

    @Test
    public void testCancelReservationFailedIfCanceled(){
        String payloadCreacion = """
                {
                  "productId": "a1e61820-bef5-471b-a63d-3bb9b034170e",
                  "quantity": 4,
                  "clientName": "pruebas",
                  "canal": "WEB"
                }
            """;

        String reservaId = given()
                .contentType(ContentType.JSON)
                .body(payloadCreacion)
                .when()
                .post("/api/Reservation")
                .then()
                .statusCode(201)
                .extract().path("id");

        // 2. PRIMERA CANCELACIÓN (Debe ser exitosa)
        given()
                .pathParam("id", reservaId)
                .when()
                .put("/api/Reservation/{id}/cancelar")
                .then()
                .statusCode(200);

        // 3. SEGUNDA CANCELACIÓN (El Caso Borde: ¡Debe fallar!)
        given()
                .pathParam("id", reservaId)
                .when()
                .put("/api/Reservation/{id}/cancelar")
                .then()
                .statusCode(409);
    }

    @Test
    public  void testCreateReservationFailsWhenInsufficientStock(){
        String payloadSobreventa = """
            {
             "productId": "ab9a5bb7-a2cd-4a18-a64d-805aa2ca33ed",
             "quantity": 25,
              "clientName": "inventario insuficiente",
              "canal": "API"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .body(payloadSobreventa)
                .when()
                .post("/api/Reservation")
                .then()
                .statusCode(409);
    }
}
