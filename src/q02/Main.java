package q02;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ContaBancaria minhaConta = new ContaBancaria("12345-6", "Cliente Principal");
        ContaBancaria contaDestino = new ContaBancaria("65432-1", "Cliente Destino");

        int opcao = 0;
        double valor;

        System.out.println("--- Bem-vindo ao Sistema Bancário Simples ---");

        System.out.println("Conta atual: " + minhaConta.getTitular() + " (Nº: " + minhaConta.getNumeroConta() + ")");
        System.out.println("Conta para transferência: " + contaDestino.getTitular() + " (Nº: " + contaDestino.getNumeroConta() + ")");

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Transferir (para a conta de destino)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                System.out.println("Opção inválida. Por favor, digite um número.");
                scanner.next();
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("\n*** Saldo atual: R$" + String.format("%.2f", minhaConta.consultarSaldo()) + " ***");
                    break;
                case 2:
                    System.out.print("Digite o valor do depósito: R$");
                    if (scanner.hasNextDouble()) {
                        valor = scanner.nextDouble();
                        minhaConta.depositar(valor);
                    } else {
                        System.out.println("Entrada inválida. Por favor, digite um valor numérico.");
                        scanner.next();
                    }
                    break;
                case 3:
                    System.out.print("Digite o valor do saque: R$");
                    if (scanner.hasNextDouble()) {
                        valor = scanner.nextDouble();
                        minhaConta.sacar(valor);
                    } else {
                        System.out.println("Entrada inválida. Por favor, digite um valor numérico.");
                        scanner.next();
                    }
                    break;
                case 4:
                    System.out.print("Digite o valor da transferência para " + contaDestino.getTitular() + ": R$");
                    if (scanner.hasNextDouble()) {
                        valor = scanner.nextDouble();
                        minhaConta.transferir(contaDestino, valor);
                    } else {
                        System.out.println("Entrada inválida. Por favor, digite um valor numérico.");
                        scanner.next();
                    }
                    break;
                case 0:
                    System.out.println("\nObrigado por utilizar o sistema. Encerrando...");
                    break;
                default:
                    System.out.println("\nOpção inválida. Tente novamente.");
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }
}