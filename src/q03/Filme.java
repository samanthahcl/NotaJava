package q03;

import java.util.Scanner;


class Filme {
    private String nome;
    private String genero;
    private int ano;
    private int duracao;
    private double somaNotas;
    private int qtdAvaliacoes;

    // CONSTRUTOR PADRÃO (Sem Argumentos)
    public Filme() {
        this.nome = "[Nenhum Título Cadastrado]";
        this.genero = "N/A";
        this.ano = 0;
        this.duracao = 0;
        this.somaNotas = 0.0;
        this.qtdAvaliacoes = 0;
    }

    // Construtor com Argumentos (Mantido para a Opção 1 - Cadastro)
    public Filme(String nome, String genero, int ano, int duracao) {
        this.nome = nome;
        this.genero = genero;
        this.ano = ano;
        this.duracao = duracao;
        this.somaNotas = 0.0;
        this.qtdAvaliacoes = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getQtdAvaliacoes() {
        return qtdAvaliacoes;
    }

    public void exibirDetalhes() {
        System.out.println("\n--- DETALHES DO TÍTULO ---");
        System.out.println("Título: " + this.nome);
        System.out.println("Gênero: " + this.genero);
        System.out.println("Ano de Lançamento: " + this.ano);
        System.out.println("Duração (minutos): " + this.duracao);

        double media = calcularMediaAvaliacoes();
        System.out.println("Média de Avaliações: " + String.format("%.1f", media));
        System.out.println("Total de Avaliações: " + this.qtdAvaliacoes);
        System.out.println("--------------------------");
    }

    public void avaliar(int nota) {
        if (nota >= 0 && nota <= 10) {
            this.somaNotas += nota;
            this.qtdAvaliacoes++;
            System.out.println("Avaliação registrada com sucesso! Nota " + nota + " para " + this.nome + ".");
        } else {
            System.out.println("Erro: A nota deve estar entre 0 e 10.");
        }
    }

    public double calcularMediaAvaliacoes() {
        if (this.qtdAvaliacoes == 0) {
            return 0.0;
        }
        return this.somaNotas / this.qtdAvaliacoes;
    }
}