package teste;

import comissao.Venda;
import comissao.ComissaoVendas;
import estoque.Produto;
import estoque.Estoque;
import juros.Juros;

import com.google.gson.Gson;

import java.io.FileReader;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

// Wrappers para JSON
class VendasWrapper {
    List<Venda> vendas;
}

class EstoqueWrapper {
    List<Produto> estoque;
}

public class TestesBasicos {

    public static void main(String[] args) throws Exception {
        Gson gson = new Gson();

        FileReader readerVendas = new FileReader("data/vendas.json");
        VendasWrapper wrapper = gson.fromJson(readerVendas, VendasWrapper.class);
        readerVendas.close();
        List<Venda> vendas = wrapper.vendas;

        Map<String, Double> resultadoComissao = ComissaoVendas.calcularComissoes(vendas);
        System.out.println("=== Teste ComissaoVendas ===");
        for (String vendedor : resultadoComissao.keySet()) {
            System.out.printf("%s: R$ %.2f\n", vendedor, resultadoComissao.get(vendedor));
        }

        FileReader readerEstoque = new FileReader("data/estoque.json");
        EstoqueWrapper estoqueWrapper = gson.fromJson(readerEstoque, EstoqueWrapper.class);
        readerEstoque.close();
        List<Produto> produtos = estoqueWrapper.estoque;

        System.out.println("\n=== Teste Estoque ===");
        Estoque.imprimirEstoque(produtos);

        System.out.println("\n=== Teste Juros ===");
        double valorOriginal = 1000.0;
        LocalDate vencimento = LocalDate.of(2025, 11, 20);
        double juros = Juros.calcularJuros(valorOriginal, vencimento);

        System.out.println("Valor original: R$ " + valorOriginal);
        System.out.println("Data de vencimento: " + vencimento);
        System.out.println("Juros acumulados: R$ " + juros);
    }
}
