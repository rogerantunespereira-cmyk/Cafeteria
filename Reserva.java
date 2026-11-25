public class Reserva extends Cliente {
    private Mesas mesas; 
    private Cliente cliente;
    private int numero_mesas;

    public Reserva(Mesas mesas, Cliente cliente, int numero_mesa) {
        this.mesas = mesas;
        this.cliente = cliente;
        this.numero_mesas = numero_mesas;
    }

    public void exibirMesas(){
        System.out.println("aqui ta as mesas no bglh " + mesas);
        System.out.println("fbaughqaig " + cliente);
        System.out.println("jiajfoa " + numero_mesas);
    }

    public getMesas(){
        return mesas;
    }

    public getCliente(){
        return cliente;
    }
    
    public getNumeroMesas(){
        return numero_mesas;
    }
}

