public class Entregas {
    private Cliente cliente;
    private Produtos produtos;
    private Pedidos pedidos;
    private Motoboy motoboy;

    public Entregas(Cliente cliente, Produtos produtos, Pedidos pedidos, Motoboy motoboy)
            throws MotoboyOcupadoException {
        if (motoboy == null) {
            throw new IllegalArgumentException("É necessário informar um motoboy.");
        }

        motoboy.ocuparEntrega();
        this.cliente = cliente;
        this.produtos = produtos;
        this.pedidos = pedidos;
        this.motoboy = motoboy;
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

    public Pedidos getPedidos() {
        return pedidos;
    }

    public void setPedidos(Pedidos pedidos) {
        this.pedidos = pedidos;
    }

    public Motoboy getMotoboy() {
        return motoboy;
    }

    public void setMotoboy(Motoboy motoboy) {
        this.motoboy = motoboy;
    }

    public void finalizarEntrega() {
        motoboy.finalizarEntrega();
    }

    public void exibirEntrega() {
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Email: " + cliente.getEmail());
        System.out.println("Endereço: " + cliente.getEndereco());
        System.out.println("Produto: " + produtos.getNome());
        System.out.println("Preço: " + produtos.getPreco());
        System.out.println("Quantidade: " + produtos.getQuantidade());
        System.out.println("Motoboy: " + motoboy.getNome());
        System.out.println("--------------------------" + "\n");
    }
}