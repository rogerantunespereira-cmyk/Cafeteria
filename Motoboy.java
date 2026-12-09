public class Motoboy {
    private String nome;
    private String telefone;
    private int id;
    private boolean ocupado;

    public Motoboy(String nome, String telefone, int id) {
        this.nome = nome;
        this.telefone = telefone;
        this.id = id;
        this.ocupado = false;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void ocuparEntrega() throws MotoboyOcupadoException {
        if (ocupado) {
            throw new MotoboyOcupadoException(
                "Motoboy " + nome + " está ocupado com outra entrega."
            );
        }
        ocupado = true;
    }

    public void finalizarEntrega() {
        ocupado = false;
    }

    public void exibirMotoboy() {
        System.out.println("Nome: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("ID: " + id);
        System.out.println("Ocupado: " + (ocupado ? "Sim" : "Não"));
        System.out.println("--------------------------" + "\n");
    }
}
