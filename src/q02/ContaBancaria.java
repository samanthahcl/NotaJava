package q02;
import java.util.Scanner;
public class ContaBancaria {
    private String numeroConta;
    private String titular;
    private double saldo;

    public ContaBancaria(String numeroConta, String titular) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0.0;
    }

    public double consultarSaldo() {
        return this.saldo;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public String getTitular() {
        return titular;
    }


    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + String.format("%.2f", valor) + " realizado com sucesso.");
        } else {
            System.out.println("Erro: O valor do depósito deve ser positivo.");
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: O valor do saque deve ser positivo.");
            return;
        }

        if (this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + String.format("%.2f", valor) + " realizado com sucesso.");
        } else {
            System.out.println("Erro: Saldo insuficiente. Saldo atual: R$" + String.format("%.2f", this.saldo));
        }
    }

    public void transferir(ContaBancaria destino, double valor) {
        if (valor <= 0) {
            System.out.println("Erro: O valor da transferência deve ser positivo.");
            return;
        }

        if (this.saldo >= valor) {
            this.saldo -= valor;
            destino.depositar(valor);
            System.out.println("Transferência de R$" + String.format("%.2f", valor) + " para a conta de " + destino.getTitular() + " realizada com sucesso.");
        } else {
            System.out.println("Erro na transferência: Saldo insuficiente. Saldo atual: R$" + String.format("%.2f", this.saldo));
        }
    }
}
