package q04a;

class ClinicoGeral extends Medico {
    private boolean atendeEmCasa;

    public ClinicoGeral(String nome, int crm, boolean trabalhaNoHospital, boolean atendeEmCasa) {
        super(nome, crm, trabalhaNoHospital);
        this.atendeEmCasa = atendeEmCasa;
    }

    public void receitar() {
        System.out.println("O Clínico Geral " + this.nome + " está prescrevendo um medicamento ao paciente.");
    }

    public void tratarPaciente() {
        System.out.println("O Clínico Geral " + this.nome + " está avaliando sintomas e fazendo um diagnóstico primário.");
    }

    public void exibirDetalhes() {
        super.exibirInformacoesBase();
        String status = atendeEmCasa ? "Sim" : "Não";
        System.out.println("Atende em Casa: " + status);
        System.out.println("---");
    }
}