package q01;

public class Funcionario {
    int matricula;
    String nome;
    Double SB, SL, deducao;

    public void Salariol(){
        SL = SB - (SB * 0.15);
    }

    public void Deducao(){
        deducao = (SB * 0.15);
    }
}


