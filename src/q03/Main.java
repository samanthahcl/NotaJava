package q03;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // CORREÇÃO: Inicializando com o novo construtor padrão (sem argumentos)
        Filme filmeCadastrado = new Filme();

        int opcao = 0;

        System.out.println("--- Gerenciador de Títulos de Streaming ---");

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Cadastrar um título");
            System.out.println("2. Exibir detalhes do título");
            System.out.println("3. Avaliar o título");
            System.out.println("4. Calcular e exibir média das avaliações");
            System.out.println("5. Encerrar o programa");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Opção inválida. Por favor, digite um número.");
                scanner.next();
                continue;
            }

            // Checagem de placeholder para forçar o cadastro
            if (opcao != 1 && opcao != 5 && filmeCadastrado.getNome().equals("[Nenhum Título Cadastrado]")) {
                System.out.println("\nERRO: Você deve primeiro cadastrar um título (Opção 1) antes de prosseguir.");
                continue;
            }

            switch (opcao) {
                case 1:
                    // 1. Cadastrar Título
                    System.out.println("\n--- CADASTRO DE TÍTULO ---");
                    System.out.print("Nome do título: ");
                    String nome = scanner.nextLine();

                    System.out.print("Gênero: ");
                    String genero = scanner.nextLine();

                    int ano = 0;
                    System.out.print("Ano de Lançamento: ");
                    if (scanner.hasNextInt()) {
                        ano = scanner.nextInt();
                    } else {
                        System.out.println("Entrada de ano inválida.");
                        scanner.next();
                        break;
                    }

                    int duracao = 0;
                    System.out.print("Duração (em minutos): ");
                    if (scanner.hasNextInt()) {
                        duracao = scanner.nextInt();
                    } else {
                        System.out.println("Entrada de duração inválida.");
                        scanner.next();
                        break;
                    }

                    // CRIAÇÃO DO NOVO OBJETO Filme (Usando o construtor com argumentos)
                    filmeCadastrado = new Filme(nome, genero, ano, duracao);
                    System.out.println("\nTítulo '" + filmeCadastrado.getNome() + "' cadastrado com sucesso!");
                    break;

                case 2:
                    // 2. Exibir Detalhes
                    filmeCadastrado.exibirDetalhes();
                    break;

                case 3:
                    // 3. Avaliar Título
                    System.out.print("Digite sua avaliação para " + filmeCadastrado.getNome() + " (0 a 10): ");
                    if (scanner.hasNextInt()) {
                        int nota = scanner.nextInt();
                        filmeCadastrado.avaliar(nota);
                    } else {
                        System.out.println("Entrada de nota inválida.");
                        scanner.next();
                    }
                    break;

                case 4:
                    // 4. Calcular e Exibir Média
                    double media = filmeCadastrado.calcularMediaAvaliacoes();
                    int total = filmeCadastrado.getQtdAvaliacoes();
                    System.out.println("\n*** MÉDIA DE AVALIAÇÕES ***");
                    System.out.println("Título: " + filmeCadastrado.getNome());
                    System.out.println("Média atual: " + String.format("%.1f", media));
                    System.out.println("Total de votos: " + total);
                    System.out.println("***************************");
                    break;

                case 5:
                    // 5. Encerrar
                    System.out.println("\nPrograma encerrado. Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida. Escolha uma opção de 1 a 5.");
                    break;
            }
        } while (opcao != 5);

        scanner.close();
    }
}