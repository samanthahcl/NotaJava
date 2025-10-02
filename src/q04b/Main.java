package q04b;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Sistema de Vendas com Herança ---");

        // 1. Cadastro: Objetos Cliente e Vendedor são criados como 'Pessoas' especializadas
        Cliente cliente1 = new Cliente("Ricardo Almeida", "999.888.777-66");
        Vendedor vendedorA = new Vendedor("Luciana Santos", 1122);

        System.out.println("\nEntidades cadastradas:");
        cliente1.exibirInfo();
        vendedorA.exibirInfo();

        // 2. Registro do Pedido (Associação)
        Pedido pedido1 = new Pedido(2025001, "02/10/2025", 550.00, cliente1, vendedorA);

        // 3. Exibir Detalhes
        pedido1.exibirDetalhes();

        // Novo pedido pelo mesmo vendedor e cliente, demonstrando o 1:N
        Pedido pedido2 = new Pedido(2025002, "03/10/2025", 15.99, cliente1, vendedorA);
        pedido2.exibirDetalhes();
    }
}