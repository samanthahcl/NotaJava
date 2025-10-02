package q04b;

class Cliente extends Pessoa {
    private String cpf;

    public Cliente(String nome, String cpf) {
        super(nome); // Chama o construtor da classe Pessoa
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void exibirInfo() {
        System.out.println("Cliente: " + getNome() + " (CPF: " + cpf + ")");
    }
}