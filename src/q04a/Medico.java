package q04a;

class Medico {
    protected String nome;
    protected int crm;
    protected boolean trabalhaNoHospital;

    public Medico(String nome, int crm, boolean trabalhaNoHospital) {
        this.nome = nome;
        this.crm = crm;
        this.trabalhaNoHospital = trabalhaNoHospital;
    }

    public void tratarPaciente() {
        System.out.println(this.nome + " (CRM: " + this.crm + ") está realizando um tratamento geral no paciente.");
    }

    public void exibirInformacoesBase() {
        System.out.println("Nome: " + nome);
        System.out.println("CRM: " + crm);
        String status = trabalhaNoHospital ? "Sim" : "Não";
        System.out.println("Trabalha no Hospital: " + status);
    }
}