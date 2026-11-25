public class Estoque {
    private Produtos produtos;
    private int quantidade;
    private String id_fornecedor;

    public Estoque(Produtos produtos, int quantidade, String id_fornecedor) {
        this.produtos = produtos;
        this.quantidade = quantidade;
        this.id_fornecedor = id_fornecedor;
    }

    public Produtos getProdutos() {
        return produtos;
    }

    public void setProdutos(Produtos produtos) {
        this.produtos = produtos;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getId_fornecedor() {
        return id_fornecedor;
    }

    public void setId_fornecedor(String id_fornecedor) {
        this.id_fornecedor = id_fornecedor;
    }

    public void exibirEstoque() {
        System.out.println("Produto: " + produtos.getNome());
        System.out.println("Preço: " + produtos.getPreco());
        System.out.println("Quantidade: " + quantidade);
        System.out.println("ID do Fornecedor: " + id_fornecedor);
        System.out.println("--------------------------" + "\n");
    }
}