package q04a;

class Cirurgiao extends Medico {

    public Cirurgiao(String nome, int crm, boolean trabalhaNoHospital) {
        super(nome, crm, trabalhaNoHospital);
    }

    public void fazerIncisao() {
        System.out.println("O Cirurgião " + this.nome + " está preparando a incisão cirúrgica.");
    }

    public void tratarPaciente() {
        System.out.println("O Cirurgião " + this.nome + " está realizando um procedimento invasivo/cirúrgico.");
    }

    public void exibirDetalhes() {
        super.exibirInformacoesBase();
        System.out.println("Especialidade: Cirurgia");
        System.out.println("---");
    }
}
