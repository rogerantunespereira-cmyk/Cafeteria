public class Mesas {
    private int numero;
    private boolean disponivel;

    public Mesas(int numero, boolean disponivel) {
        this.numero = numero;
        this.disponivel = disponivel;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public static Mesas reservarMesa(Mesas[] mesas) throws MesasOcupadasException {
        for (Mesas mesa : mesas) {
            if (mesa.isDisponivel()) {
                mesa.setDisponivel(false);
                return mesa;
            }
        }

        throw new MesasOcupadasException("Todas as mesas estão ocupadas.");
    }

    public void exibirMesa() {
        System.out.println("Número da Mesa: " + numero);
        System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
        System.out.println("--------------------------" + "\n");
    }

    
}
