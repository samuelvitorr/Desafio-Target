package com.desafioTecnicoTarget.desafio.services;

import com.desafioTecnicoTarget.desafio.service.ComissaoService;
import com.desafioTecnicoTarget.desafio.util.JsonReader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ComissaoServiceTest {

    private ComissaoService comissaoService;

    @BeforeEach
    void setUp() {
        JsonReader jsonReader = new JsonReader();
        comissaoService = new ComissaoService(jsonReader);
    }

    @Test
    void testarCalculoComissoes() {
        Map<String, Double> comissoes = comissaoService.calcularComissoes();

        assertNotNull(comissoes);
        assertTrue(comissoes.containsKey("João Silva"));
        assertTrue(comissoes.containsKey("Maria Souza"));

        double comissaoJoao = comissoes.get("João Silva");
        double comissaoMaria = comissoes.get("Maria Souza");

        assertTrue(comissaoJoao > 0);
        assertTrue(comissaoMaria > 0);
    }
}
