package com.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.junit.Before;
import org.junit.Test;

import static com.restfulbooker.utils.PayloadReader.lerPayload;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Testes de Filtros e Buscas
 */
public class BookingFilterTest extends BaseTest {

    private static final String PAYLOAD_RESERVA = lerPayload("reserva/criar-padrao.json");
    private static final JsonPath JSON_RESERVA = JsonPath.from(PAYLOAD_RESERVA);

    private static final String PRIMEIRO_NOME_RESERVA = JSON_RESERVA.getString("firstname");
    private static final String SOBRENOME_RESERVA = JSON_RESERVA.getString("lastname");
    private static final String DATA_ENTRADA_RESERVA = JSON_RESERVA.getString("bookingdates.checkin");
    private static final String DATA_SAIDA_RESERVA = JSON_RESERVA.getString("bookingdates.checkout");

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    public void deveFiltrarReservasPorPrimeiroNome() {
        given()
                .spec(getSpecRequest())
                .queryParam("firstname", PRIMEIRO_NOME_RESERVA)
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("$", isA(java.util.List.class));
    }

    @Test
    public void deveFiltrarReservasPorSobrenome() {
        given()
                .spec(getSpecRequest())
                .queryParam("lastname", SOBRENOME_RESERVA)
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("$", isA(java.util.List.class));
    }

    @Test
    public void deveFiltrarReservasPorDataDeEntrada() {
        given()
                .spec(getSpecRequest())
                .queryParam("checkin", DATA_ENTRADA_RESERVA)
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("$", isA(java.util.List.class));
    }

    @Test
    public void deveFiltrarReservasPorDataDeSaida() {
        given()
                .spec(getSpecRequest())
                .queryParam("checkout", DATA_SAIDA_RESERVA)
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("$", isA(java.util.List.class));
    }

    @Test
    public void deveFiltrarReservasPorMultiplosCriterios() {
        given()
                .spec(getSpecRequest())
                .queryParam("firstname", PRIMEIRO_NOME_RESERVA)
                .queryParam("lastname", SOBRENOME_RESERVA)
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("$", isA(java.util.List.class));
    }

    @Test
    public void devePesquisarComPrimeiroNomeInexistente() {
        given()
                .spec(getSpecRequest())
                .queryParam("firstname", "NonExistentName12345")
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("$", isA(java.util.List.class))
                .body("$", hasSize(0));
    }

    @Test
    public void devePesquisarComResultadoVazio() {
        given()
                .spec(getSpecRequest())
                .queryParam("firstname", "XYZ123NonExistent")
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("$", empty());
    }

    @Test
    public void deveFiltrarComFormatoDeDataInvalido() {
        given()
                .spec(getSpecRequest())
                .queryParam("checkin", "data-invalida")
                .when()
                .get("/booking")
                .then()
                .statusCode(400);
    }

    @Test
    public void deveFiltrarComCaracteresEspeciais() {
        given()
                .spec(getSpecRequest())
                .queryParam("firstname", PRIMEIRO_NOME_RESERVA + "@#$")
                .when()
                .get("/booking")
                .then()
                .statusCode(200);
    }

    @Test
    public void deveValidarPaginacaoComLimite() {
        given()
                .spec(getSpecRequest())
                .queryParam("limit", "5")
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("$", isA(java.util.List.class));
    }

    @Test
    public void deveValidarPaginacaoComSkip() {
        given()
                .spec(getSpecRequest())
                .queryParam("skip", "5")
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("$", isA(java.util.List.class));
    }

    @Test
    public void deveValidarOrdenacaoPorPrimeiroNome() {
        given()
                .spec(getSpecRequest())
                .queryParam("sort", "firstname")
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("$", isA(java.util.List.class));
    }
}
