package estoque;

public class Produto {
    public int codigoProduto;
    public String descricaoProduto;
    public int estoque;

    public Produto() {
    }

    public Produto(int codigoProduto, String descricaoProduto, int estoque) {
        this.codigoProduto = codigoProduto;
        this.descricaoProduto = descricaoProduto;
        this.estoque = estoque;
    }
}
