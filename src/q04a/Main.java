package q04a;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Sistema Hospitalar (Demonstração de Herança) ---");

        ClinicoGeral drHouse = new ClinicoGeral("Dr. House", 10254, true, false);
        System.out.println("\n== Detalhes: Clínico Geral ==");
        drHouse.exibirDetalhes();

        // Exemplo de acesso e modificação direta de atributos (porque são 'protected')
        drHouse.crm = 10000;
        System.out.println("CRM alterado diretamente. Novo CRM: " + drHouse.crm);

        drHouse.tratarPaciente();
        drHouse.receitar();

        Cirurgiao draBailey = new Cirurgiao("Dra. Bailey", 98765, true);
        System.out.println("\n== Detalhes: Cirurgião ==");
        draBailey.exibirDetalhes();

        draBailey.tratarPaciente();
        draBailey.fazerIncisao();
    }
}