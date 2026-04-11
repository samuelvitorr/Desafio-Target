package com.desafioTecnicoTarget.desafio.service;

import org.springframework.stereotype.Service;

import com.desafioTecnicoTarget.desafio.domain.Venda;
import com.desafioTecnicoTarget.desafio.domain.VendasWrapper;
import com.desafioTecnicoTarget.desafio.util.JsonReader;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ComissaoService {

    private final JsonReader jsonReader;

    public ComissaoService(JsonReader jsonReader) {
        this.jsonReader = jsonReader;
    }

    public Map<String, Double> calcularComissoes() {
        VendasWrapper wrapper = jsonReader.readJsonFromResources("vendas.json", VendasWrapper.class);
        List<Venda> vendas = wrapper.getVendas();

        Map<String, Double> comissoes = new HashMap<>();

        for (Venda venda : vendas) {
            double valor = venda.getValor();
            double comissao = 0;

            if (valor >= 500)
                comissao = valor * 0.05;
            else if (valor >= 100)
                comissao = valor * 0.01;

            BigDecimal total = BigDecimal.valueOf(comissoes.getOrDefault(venda.getVendedor(), 0.0))
                    .add(BigDecimal.valueOf(comissao))
                    .setScale(2, RoundingMode.HALF_UP);

            comissoes.put(venda.getVendedor(), total.doubleValue());
        }

        return comissoes;
    }
}
