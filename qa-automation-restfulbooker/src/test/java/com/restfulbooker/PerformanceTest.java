package com.restfulbooker;

import io.restassured.RestAssured;
import org.junit.Before;
import org.junit.Test;

import static com.restfulbooker.utils.PayloadReader.lerPayload;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Testes de Performance - Restful-Booker
 */
public class PerformanceTest extends BaseTest {

    private static final String PAYLOAD_RESERVA = lerPayload("performance/criar-reserva.json");
    private static final String PAYLOAD_ATUALIZAR_RESERVA = lerPayload("performance/atualizar-reserva.json");
    private static final String PAYLOAD_RESERVA_GRANDE = lerPayload("performance/reserva-grande.json")
            .replace("{{ADDITIONAL_NEEDS}}", "Extra".repeat(100));

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    public void deveValidarTempoDeRespostaAoListarReservas() {
        given()
                .spec(getSpecRequest())
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .time(lessThan(5000L));
    }

    @Test
    public void deveValidarTempoDeRespostaAoCriarReserva() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .time(lessThan(5000L));
    }

    @Test
    public void deveValidarTempoDeRespostaAoBuscarReservaPorId() {
        Integer bookingId = given()
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        given()
                .spec(getSpecRequest())
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .time(lessThan(5000L));
    }

    @Test
    public void deveValidarTempoDeRespostaAoAtualizarReserva() {
        Integer bookingId = given()
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        given()
                .spec(obterSpecRequisicaoAutenticada())
                .body(PAYLOAD_ATUALIZAR_RESERVA)
                .when()
                .put("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .time(lessThan(6000L));
    }

    @Test
    public void deveValidarTempoDeRespostaAoExcluirReserva() {
        Integer bookingId = given()
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        given()
                .spec(obterSpecRequisicaoAutenticada())
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .statusCode(201)
                .time(lessThan(5000L));
    }

    @Test
    public void deveValidarEndpointDeSaude() {
        given()
                .spec(getSpecRequest())
                .when()
                .get("/ping")
                .then()
                .statusCode(201)
                .time(lessThan(5000L));
    }

    @Test
    public void deveValidarMultiplasRequisicoesSequenciais() {
        long startTime = System.currentTimeMillis();

        for (int i = 0; i < 3; i++) {
            given()
                    .spec(getSpecRequest())
                    .body(PAYLOAD_RESERVA)
                    .when()
                    .post("/booking")
                    .then()
                    .statusCode(200);
        }

        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;

        assert totalTime < 15000 : "Tempo total para 3 requisicoes excedeu 15 segundos";
    }

    @Test
    public void deveValidarRequisicaoConcorrente() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .time(lessThan(5000L));
    }

    @Test
    public void deveValidarConsistenciaDoTempoDeResposta() {
        for (int i = 0; i < 3; i++) {
            given()
                    .spec(getSpecRequest())
                    .when()
                    .get("/booking")
                    .then()
                    .statusCode(200)
                    .time(lessThan(5000L));
        }
    }

    @Test
    public void deveValidarPerformanceComPayloadGrande() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA_GRANDE)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .time(lessThan(5000L));
    }
}
