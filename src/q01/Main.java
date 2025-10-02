package q01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Funcionario fc = new Funcionario();

        System.out.println("Digite a matricula: ");
        fc.matricula = sc.nextInt();
        System.out.println("Digite o nome: ");
        fc.nome = sc.next();
        System.out.println("Digite o salario: ");
        fc.SB = sc.nextDouble();
        fc.Salariol();
        fc.Deducao();

        System.out.println("Matricula: "+ fc.matricula + " nome: " + fc.nome + " Dedução: " + fc.deducao + " salario liquido: "+ fc.SL);
    }
}

