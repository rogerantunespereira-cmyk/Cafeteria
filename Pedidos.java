public class Pedidos {
    private Cliente cliente;
    private Produtos produtos;

    public Pedidos(Cliente cliente, Produtos produtos) {
        this.cliente = cliente;
        this.produtos = produtos;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Produtos getProdutos() {
        return produtos;
    }

    public void setProdutos(Produtos produtos) {
        this.produtos = produtos;
    }

    public void exibirPedido() {
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Email: " + cliente.getEmail());
        System.out.println("Endereço: " + cliente.getEndereco());
        System.out.println("Produto: " + produtos.getNome());
        System.out.println("Preço: " + produtos.getPreco());
        System.out.println("Quantidade: " + produtos.getQuantidade());
        System.out.println("--------------------------" + "\n");
    }
}