package com.desafioTecnicoTarget.desafio.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;

@Component
public class JsonReader {

    private final ObjectMapper mapper = new ObjectMapper();

    public <T> T readJsonFromResources(String filename, Class<T> clazz) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(filename)) {
            if (is == null) {
                throw new RuntimeException("Arquivo não encontrado no resources: " + filename);
            }
            return mapper.readValue(is, clazz);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler JSON: " + filename, e);
        }
    }
}
