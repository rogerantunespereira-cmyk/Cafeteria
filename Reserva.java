public class Reserva {
    private Mesas mesas; 
    private Cliente cliente;
    private int numero_mesas;

    public Reserva(Mesas mesas, Cliente cliente, int numero_mesa) {
        this.mesas = mesas;
        this.cliente = cliente;
        this.numero_mesas = numero_mesas;
    }

    public void exibirReservas() {
        System.out.println("Número da Mesa: " + mesas.getNumero());
        System.out.println("Disponível: " + (mesas.isDisponivel() ? "Sim" : "Não"));
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("--------------------------" + "\n");
    }

    public Mesas getMesas() {
        return mesas;
    }

    public Cliente getCliente() {
        return cliente;
    }
    
    public int getNumeroMesas() {
        return numero_mesas;
    }

    public void setMesas(Mesas mesas) {
        this.mesas = mesas;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setNumeroMesas(int numero_mesas) {
        this.numero_mesas = numero_mesas;
    }
}

