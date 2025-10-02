package q04b;

class Pedido {
    private int numero;
    private String data;
    private double valorTotal;

    // Associações
    private Cliente cliente;
    private Vendedor vendedor;

    public Pedido(int numero, String data, double valorTotal, Cliente cliente, Vendedor vendedor) {
        this.numero = numero;
        this.data = data;
        this.valorTotal = valorTotal;
        this.cliente = cliente;
        this.vendedor = vendedor;
    }

    public void exibirDetalhes() {
        System.out.println("\n--- DETALHES DO PEDIDO ---");
        System.out.println("Número do Pedido: " + numero);
        System.out.println("Data: " + data);
        System.out.println("Valor Total: R$" + String.format("%.2f", valorTotal));

        System.out.println("\n[Informações do Cliente]");
        cliente.exibirInfo();

        System.out.println("\n[Informações do Vendedor]");
        vendedor.exibirInfo();
        System.out.println("--------------------------");
    }
}