package comissao;

import java.util.*;

public class ComissaoVendas {

    public static Map<String, Double> calcularComissoes(List<Venda> vendas) {
        Map<String, Double> comissoes = new HashMap<>();

        for (Venda venda : vendas) {
            double comissao = 0;
            if (venda.valor >= 500) {
                comissao = venda.valor * 0.05;
            } else if (venda.valor >= 100) {
                comissao = venda.valor * 0.01;
            }
            comissoes.put(venda.vendedor,
                    comissoes.getOrDefault(venda.vendedor, 0.0) + comissao);
        }

        return comissoes;
    }
}
