package com.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.junit.Before;
import org.junit.Test;

import static com.restfulbooker.utils.PayloadReader.lerPayload;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Testes CRUD de Reservas
 */
public class BookingCRUDTest extends BaseTest {

    private static final String PAYLOAD_RESERVA = lerPayload("reserva/criar-padrao.json");
    private static final String PAYLOAD_ATUALIZAR_RESERVA = lerPayload("reserva/atualizar-completo.json");
    private static final String PAYLOAD_ATUALIZAR_RESERVA_PARCIAL = lerPayload("reserva/atualizar-parcial.json");
    private static final String PAYLOAD_SEM_PRIMEIRO_NOME = lerPayload("reserva/sem-primeiro-nome.json");

    private static final JsonPath JSON_RESERVA = JsonPath.from(PAYLOAD_RESERVA);
    private static final JsonPath JSON_ATUALIZAR_RESERVA = JsonPath.from(PAYLOAD_ATUALIZAR_RESERVA);
    private static final JsonPath JSON_ATUALIZAR_RESERVA_PARCIAL = JsonPath.from(PAYLOAD_ATUALIZAR_RESERVA_PARCIAL);

    private static final String PRIMEIRO_NOME_RESERVA = JSON_RESERVA.getString("firstname");
    private static final String SOBRENOME_RESERVA = JSON_RESERVA.getString("lastname");
    private static final Integer PRECO_TOTAL_RESERVA = JSON_RESERVA.getInt("totalprice");
    private static final Boolean DEPOSITO_PAGO_RESERVA = JSON_RESERVA.getBoolean("depositpaid");
    private static final String NECESSIDADES_ADICIONAIS_RESERVA = JSON_RESERVA.getString("additionalneeds");

    private static final String PRIMEIRO_NOME_ATUALIZACAO = JSON_ATUALIZAR_RESERVA.getString("firstname");
    private static final String SOBRENOME_ATUALIZACAO = JSON_ATUALIZAR_RESERVA.getString("lastname");
    private static final Integer PRECO_TOTAL_ATUALIZACAO = JSON_ATUALIZAR_RESERVA.getInt("totalprice");
    private static final Boolean DEPOSITO_PAGO_ATUALIZACAO = JSON_ATUALIZAR_RESERVA.getBoolean("depositpaid");
    private static final String NECESSIDADES_ADICIONAIS_ATUALIZACAO = JSON_ATUALIZAR_RESERVA.getString("additionalneeds");

    private static final String PRIMEIRO_NOME_ATUALIZACAO_PARCIAL = JSON_ATUALIZAR_RESERVA_PARCIAL.getString("firstname");

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
        autenticarUsuario();
    }

    @Test
    public void deveCriarReserva() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .body("bookingid", notNullValue())
                .body("booking.firstname", equalTo(PRIMEIRO_NOME_RESERVA))
                .body("booking.lastname", equalTo(SOBRENOME_RESERVA))
                .body("booking.totalprice", equalTo(PRECO_TOTAL_RESERVA))
                .body("booking.depositpaid", equalTo(DEPOSITO_PAGO_RESERVA))
                .body("booking.additionalneeds", equalTo(NECESSIDADES_ADICIONAIS_RESERVA));
    }

    @Test
    public void deveListarIdsDasReservas() {
        given()
                .spec(getSpecRequest())
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("$", isA(java.util.List.class))
                .body("$", hasSize(greaterThan(0)));
    }

    @Test
    public void deveBuscarReservaPorId() {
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
                .body("firstname", equalTo(PRIMEIRO_NOME_RESERVA))
                .body("lastname", equalTo(SOBRENOME_RESERVA))
                .body("totalprice", equalTo(PRECO_TOTAL_RESERVA))
                .body("depositpaid", equalTo(DEPOSITO_PAGO_RESERVA))
                .body("additionalneeds", equalTo(NECESSIDADES_ADICIONAIS_RESERVA));
    }

    @Test
    public void deveAtualizarReservaCompleta() {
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
                .body("firstname", equalTo(PRIMEIRO_NOME_ATUALIZACAO))
                .body("lastname", equalTo(SOBRENOME_ATUALIZACAO))
                .body("totalprice", equalTo(PRECO_TOTAL_ATUALIZACAO))
                .body("depositpaid", equalTo(DEPOSITO_PAGO_ATUALIZACAO))
                .body("additionalneeds", equalTo(NECESSIDADES_ADICIONAIS_ATUALIZACAO));
    }

    @Test
    public void deveAtualizarReservaParcialmente() {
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
                .body(PAYLOAD_ATUALIZAR_RESERVA_PARCIAL)
                .when()
                .patch("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body("firstname", equalTo(PRIMEIRO_NOME_ATUALIZACAO_PARCIAL));
    }

    @Test
    public void deveExcluirReserva() {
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
                .statusCode(201);

        given()
                .spec(getSpecRequest())
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(404);
    }

    @Test
    public void deveRetornarErroAoCriarReservaSemPrimeiroNome() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_SEM_PRIMEIRO_NOME)
                .when()
                .post("/booking")
                .then()
                .statusCode(500);
    }

    @Test
    public void deveRetornarNaoEncontradoParaReservaInexistente() {
        given()
                .spec(getSpecRequest())
                .when()
                .get("/booking/999999")
                .then()
                .statusCode(404);
    }

    @Test
    public void deveBloquearAtualizacaoSemAutenticacao() {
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
                .body(PAYLOAD_RESERVA)
                .when()
                .put("/booking/" + bookingId)
                .then()
                .statusCode(403);
    }

    @Test
    public void deveBloquearExclusaoSemAutenticacao() {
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
                .delete("/booking/" + bookingId)
                .then()
                .statusCode(403);
    }
}
