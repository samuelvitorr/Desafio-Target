package com.desafioTecnicoTarget.desafio.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class JurosService {

    private static final double MULTA_DIARIA = 0.025;

    public double calcularJuros(double valorOriginal, LocalDate dataVencimento) {
        LocalDate hoje = LocalDate.now();

        if (!hoje.isAfter(dataVencimento)) {
            return 0.0;
        }

        long diasAtraso = ChronoUnit.DAYS.between(dataVencimento, hoje);

        return valorOriginal * MULTA_DIARIA * diasAtraso;
    }
}
