package com.desafioTecnicoTarget.desafio.domain;

import java.util.List;

public class EstoqueWrapper {
    private List<Produto> estoque;

    public List<Produto> getEstoque() {
        return estoque;
    }

    public void setEstoque(List<Produto> estoque) {
        this.estoque = estoque;
    }
}
