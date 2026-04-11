package com.desafioTecnicoTarget.desafio.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.desafioTecnicoTarget.desafio.service.ComissaoService;

@RestController
@RequestMapping("/api/comissoes")
public class ComissaoController {

    private final ComissaoService service;

    public ComissaoController(ComissaoService service) {
        this.service = service;
    }

    @GetMapping
    public Map<String, Double> getComissoes() {
        return service.calcularComissoes();
    }
}
