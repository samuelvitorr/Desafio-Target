package com.desafioTecnicoTarget.desafio.integration;

import com.desafioTecnicoTarget.desafio.domain.Produto;
import com.desafioTecnicoTarget.desafio.service.ComissaoService;
import com.desafioTecnicoTarget.desafio.service.EstoqueService;
import com.desafioTecnicoTarget.desafio.service.JurosService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DesafioIntegrationTest {

    private final ComissaoService comissaoService = new ComissaoService(
            new com.desafioTecnicoTarget.desafio.util.JsonReader());
    private final EstoqueService estoqueService = new EstoqueService(
            new com.desafioTecnicoTarget.desafio.util.JsonReader());
    private final JurosService jurosService = new JurosService();

    @Test
    void testarFluxoCompleto() {

        Map<String, Double> comissoes = comissaoService.calcularComissoes();
        assertNotNull(comissoes);

        Produto produto = estoqueService.movimentar(101, 20, "Entrada");
        assertTrue(produto.getEstoque() > 0);

        double juros = jurosService.calcularJuros(500, LocalDate.now().minusDays(2));
        assertEquals(500 * 0.025 * 2, juros);
    }
}
