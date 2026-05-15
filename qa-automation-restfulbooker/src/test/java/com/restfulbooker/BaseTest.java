package com.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import org.junit.Before;

import static com.restfulbooker.utils.PayloadReader.lerPayload;

/**
 * Configurações em comuns e métodos reutilizáveis
 */
public class BaseTest {

    protected static final String BASE_URL = "https://restful-booker.herokuapp.com";
    protected String tokenAutenticacao;

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    protected RequestSpecification getSpecRequest() {
        return new RequestSpecBuilder()
                .setContentType("application/json")
                .setAccept("application/json")
                .addFilter(new ResponseLoggingFilter(LogDetail.BODY))
                .build();
    }

    protected RequestSpecification obterSpecRequisicaoAutenticada() {
        return new RequestSpecBuilder()
                .setContentType("application/json")
                .setAccept("application/json")
                .addCookie("token", obterTokenAutenticacao())
                .addFilter(new ResponseLoggingFilter(LogDetail.BODY))
                .build();
    }

    /**
     * Autenticar usuário e pegar token
     */
    protected void autenticarUsuario() {
        tokenAutenticacao = RestAssured.given()
                .spec(getSpecRequest())
                .body(lerPayload("autenticacao/admin-valido.json"))
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }

    /**
     * Pegar token de autenticação
     */
    protected String obterTokenAutenticacao() {
        if (tokenAutenticacao == null) {
            autenticarUsuario();
        }
        return tokenAutenticacao;
    }

    /**
     * Limpar dados após os testes
     */
    protected void limparDados() {
        tokenAutenticacao = null;
    }
}
