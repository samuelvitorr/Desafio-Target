package com.desafioTecnicoTarget.desafio.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.desafioTecnicoTarget.desafio.DTO.JurosRequest;
import com.desafioTecnicoTarget.desafio.service.JurosService;

@RestController
@RequestMapping("/api/juros")
public class JurosController {

    private final JurosService service;

    public JurosController(JurosService service) {
        this.service = service;
    }

    @PostMapping
    public double calcular(@RequestBody JurosRequest request) {
        LocalDate data = LocalDate.parse(request.getVencimento(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        return service.calcularJuros(request.getValor(), data);
    }
}
