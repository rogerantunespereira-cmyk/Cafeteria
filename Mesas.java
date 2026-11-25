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

    public void exibirMesa() {
        System.out.println("Número da Mesa: " + numero);
        System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
        System.out.println("--------------------------" + "\n");
    }
}
