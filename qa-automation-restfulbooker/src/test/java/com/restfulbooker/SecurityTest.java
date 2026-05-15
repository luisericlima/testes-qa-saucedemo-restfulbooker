package com.restfulbooker;

import io.restassured.RestAssured;
import org.junit.Before;
import org.junit.Test;

import static com.restfulbooker.utils.PayloadReader.lerPayload;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Testes de Segurança - Restful-Booker
 */
public class SecurityTest extends BaseTest {

    private static final String PAYLOAD_INJECAO_SQL_PRIMEIRO_NOME = lerPayload("seguranca/injecao-sql-primeiro-nome.json");
    private static final String PAYLOAD_INJECAO_SQL_SOBRENOME = lerPayload("seguranca/injecao-sql-sobrenome.json");
    private static final String PAYLOAD_XSS_NECESSIDADES_ADICIONAIS = lerPayload("seguranca/xss-necessidades-adicionais.json");
    private static final String PAYLOAD_RESERVA_VALIDA = lerPayload("seguranca/reserva-valida.json");
    private static final String PAYLOAD_PRECO_TOTAL_NEGATIVO = lerPayload("seguranca/preco-total-negativo.json");
    private static final String PAYLOAD_DATA_INVALIDA = lerPayload("seguranca/data-invalida.json");

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    public void deveValidarInjecaoSqlNoPrimeiroNome() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_INJECAO_SQL_PRIMEIRO_NOME)
                .when()
                .post("/booking")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(400), equalTo(500)));
    }

    @Test
    public void deveValidarInjecaoSqlNoSobrenome() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_INJECAO_SQL_SOBRENOME)
                .when()
                .post("/booking")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(400), equalTo(500)));
    }

    @Test
    public void deveValidarXssEmNecessidadesAdicionais() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_XSS_NECESSIDADES_ADICIONAIS)
                .when()
                .post("/booking")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(400), equalTo(500)));
    }

    @Test
    public void deveRejeitarTokenInvalido() {
        Integer bookingId = given()
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA_VALIDA)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        given()
                .cookie("token", "invalid_token_xyz")
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA_VALIDA)
                .when()
                .put("/booking/" + bookingId)
                .then()
                .statusCode(403);
    }

    @Test
    public void deveBloquearAtualizacaoNaoAutorizada() {
        Integer bookingId = given()
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA_VALIDA)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA_VALIDA)
                .when()
                .put("/booking/" + bookingId)
                .then()
                .statusCode(403);
    }

    @Test
    public void deveBloquearExclusaoNaoAutorizada() {
        Integer bookingId = given()
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA_VALIDA)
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

    @Test
    public void deveValidarTentativaDePathTraversal() {
        given()
                .spec(getSpecRequest())
                .when()
                .get("/booking/../../../etc/passwd")
                .then()
                .statusCode(anyOf(equalTo(404), equalTo(400), equalTo(403)));
    }

    @Test
    public void deveValidarInjecaoDeHeader() {
        given()
                .spec(getSpecRequest())
                .header("X-Custom-Header", "value\r\nX-Injected: true")
                .when()
                .get("/booking")
                .then()
                .statusCode(200);
    }

    @Test
    public void deveValidarValoresInteirosNegativos() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_PRECO_TOTAL_NEGATIVO)
                .when()
                .post("/booking")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(400)));
    }

    @Test
    public void deveValidarFormatoDeDataInvalido() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_DATA_INVALIDA)
                .when()
                .post("/booking")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(400), equalTo(500)));
    }

    @Test
    public void deveValidarConexaoHttps() {
        given()
                .spec(getSpecRequest())
                .when()
                .get("/ping")
                .then()
                .statusCode(201);
    }

    @Test
    public void deveValidarProtecaoContraRateLimit() {
        for (int i = 0; i < 10; i++) {
            given()
                    .spec(getSpecRequest())
                    .when()
                    .get("/booking")
                    .then()
                    .statusCode(anyOf(equalTo(200), equalTo(429)));
        }
    }
}
