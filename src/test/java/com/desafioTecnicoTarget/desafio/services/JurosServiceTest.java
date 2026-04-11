package com.desafioTecnicoTarget.desafio.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.desafioTecnicoTarget.desafio.service.JurosService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class JurosServiceTest {

    private JurosService jurosService;

    @BeforeEach
    void setUp() {
        jurosService = new JurosService();
    }

    @Test
    void testarSemAtraso() {
        double juros = jurosService.calcularJuros(1000, LocalDate.now().plusDays(1));
        assertEquals(0.0, juros);
    }

    @Test
    void testarComAtraso() {
        LocalDate vencimento = LocalDate.now().minusDays(4);
        double juros = jurosService.calcularJuros(1000, vencimento);
        assertEquals(1000 * 0.025 * 4, juros);
    }
}
