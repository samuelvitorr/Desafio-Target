package com.desafioTecnicoTarget.desafio.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.desafioTecnicoTarget.desafio.domain.Produto;
import com.desafioTecnicoTarget.desafio.service.EstoqueService;

@RestController
@RequestMapping("/api/estoque")
public class EstoqueController {

    private final EstoqueService service;

    public EstoqueController(EstoqueService service) {
        this.service = service;
    }

    @PostMapping("/movimentar")
    public Produto movimentar(@RequestBody EstoqueMovimento request) {
        return service.movimentar(request.getCodigo(), request.getQuantidade(), request.getDescricao());
    }
}
