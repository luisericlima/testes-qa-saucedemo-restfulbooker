package com.restfulbooker;

import io.restassured.RestAssured;
import org.junit.Before;
import org.junit.Test;

import static com.restfulbooker.utils.PayloadReader.lerPayload;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Testes de Autenticação
 */
public class AuthenticationTest extends BaseTest {

    private static final String PAYLOAD_AUTENTICACAO_VALIDA = lerPayload("autenticacao/admin-valido.json");
    private static final String PAYLOAD_USUARIO_INVALIDO = lerPayload("autenticacao/usuario-invalido.json");
    private static final String PAYLOAD_SENHA_INVALIDA = lerPayload("autenticacao/senha-invalida.json");
    private static final String PAYLOAD_USUARIO_VAZIO = lerPayload("autenticacao/usuario-vazio.json");
    private static final String PAYLOAD_SENHA_VAZIA = lerPayload("autenticacao/senha-vazia.json");
    private static final String PAYLOAD_RESERVA = lerPayload("reserva/criar-padrao.json");

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    public void deveAutenticarComCredenciaisValidas() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_AUTENTICACAO_VALIDA)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .body("token", notNullValue())
                .body("token", isA(String.class));
    }

    @Test
    public void deveRejeitarUsuarioInvalido() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_USUARIO_INVALIDO)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .body("reason", containsString("Bad credentials"));
    }

    @Test
    public void deveRejeitarSenhaInvalida() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_SENHA_INVALIDA)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .body("reason", containsString("Bad credentials"));
    }

    @Test
    public void deveRejeitarUsuarioVazio() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_USUARIO_VAZIO)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .body("reason", containsString("Bad credentials"));
    }

    @Test
    public void deveRejeitarSenhaVazia() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_SENHA_VAZIA)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .body("reason", containsString("Bad credentials"));
    }

    @Test
    public void deveValidarTempoDeRespostaDaAutenticacao() {
        given()
                .spec(getSpecRequest())
                .body(PAYLOAD_AUTENTICACAO_VALIDA)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .time(lessThan(3000L));
    }

    @Test
    public void devePermitirUsarTokenEmRequisicoes() {
        autenticarUsuario();

        given()
                .spec(obterSpecRequisicaoAutenticada())
                .when()
                .get("/booking")
                .then()
                .statusCode(200);
    }

    @Test
    public void deveRejeitarTokenInvalido() {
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
                .cookie("token", "invalid_token_12345")
                .spec(getSpecRequest())
                .body(PAYLOAD_RESERVA)
                .when()
                .put("/booking/" + bookingId)
                .then()
                .statusCode(403);
    }

    @Test
    public void deveValidarExistenciaDoEndpointDeAutenticacao() {
        given()
                .spec(getSpecRequest())
                .when()
                .post("/auth")
                .then()
                .statusCode(anyOf(equalTo(200), equalTo(400), equalTo(500)));
    }
}
