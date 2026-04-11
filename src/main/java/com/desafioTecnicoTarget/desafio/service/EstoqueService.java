package com.desafioTecnicoTarget.desafio.service;

import org.springframework.stereotype.Service;

import com.desafioTecnicoTarget.desafio.domain.Produto;
import com.desafioTecnicoTarget.desafio.domain.EstoqueWrapper;
import com.desafioTecnicoTarget.desafio.util.JsonReader;

@Service
public class EstoqueService {

    private final JsonReader jsonReader;

    public EstoqueService(JsonReader jsonReader) {
        this.jsonReader = jsonReader;
    }

    public Produto movimentar(int codigo, int quantidade, String descricao) {
        EstoqueWrapper wrapper = jsonReader.readJsonFromResources("estoque.json", EstoqueWrapper.class);

        for (Produto p : wrapper.getEstoque()) {
            if (p.getCodigoProduto() == codigo) {
                p.setEstoque(p.getEstoque() + quantidade);
                return p;
            }
        }
        throw new RuntimeException("Produto não encontrado");
    }
}
