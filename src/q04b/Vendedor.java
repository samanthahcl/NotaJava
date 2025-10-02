package q04b;

class Vendedor extends Pessoa {
    private int matricula;

    public Vendedor(String nome, int matricula) {
        super(nome); // Chama o construtor da classe Pessoa
        this.matricula = matricula;
    }

    public int getMatricula() {
        return matricula;
    }

    public void exibirInfo() {
        System.out.println("Vendedor: " + getNome() + " (Matrícula: " + matricula + ")");
    }
}