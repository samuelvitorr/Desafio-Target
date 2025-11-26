package estoque;

import java.util.List;

public class Estoque {

    public static void imprimirEstoque(List<Produto> produtos) {
        for (Produto p : produtos) {
            System.out.println("Produto: " + p.descricaoProduto);
            System.out.println("Estoque final: " + p.estoque);
            System.out.println();
        }
    }
}
