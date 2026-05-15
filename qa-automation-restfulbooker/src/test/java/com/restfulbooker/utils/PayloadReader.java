package com.restfulbooker.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class PayloadReader {

    private PayloadReader() {
    }

    public static String lerPayload(String nomeArquivo) {
        return readPayload(nomeArquivo);
    }

    public static String readPayload(String nomeArquivo) {
        String caminhoRecurso = "massas/" + nomeArquivo;

        try (InputStream fluxoEntrada = PayloadReader.class
                .getClassLoader()
                .getResourceAsStream(caminhoRecurso)) {

            if (fluxoEntrada == null) {
                throw new IllegalArgumentException("Massa de teste não encontrada em src/test/resources/" + caminhoRecurso);
            }

            return new String(fluxoEntrada.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler massa de teste: " + caminhoRecurso, e);
        }
    }
}
