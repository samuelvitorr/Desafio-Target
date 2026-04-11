package com.desafioTecnicoTarget.desafio.services;

import com.desafioTecnicoTarget.desafio.domain.Produto;
import com.desafioTecnicoTarget.desafio.service.EstoqueService;
import com.desafioTecnicoTarget.desafio.util.JsonReader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstoqueServiceTest {

    private EstoqueService estoqueService;

    @BeforeEach
    void setUp() {
        JsonReader jsonReader = new JsonReader();
        estoqueService = new EstoqueService(jsonReader);
    }

    @Test
    void testarMovimentarEntrada() {
        Produto produto = estoqueService.movimentar(101, 10, "Entrada");
        assertEquals(160, produto.getEstoque());
    }

    @Test
    void testarMovimentarSaida() {
        Produto produto = estoqueService.movimentar(102, -5, "Saída");
        assertEquals(70, produto.getEstoque());
    }

    @Test
    void testarProdutoNaoExistente() {
        Exception exception = assertThrows(RuntimeException.class, () -> estoqueService.movimentar(999, 10, "Teste"));
        assertEquals("Produto não encontrado", exception.getMessage());
    }
}
