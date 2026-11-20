import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        GerenciadorEnergia gerenciador = new GerenciadorEnergia();
        int opcao;

        do {
            System.out.println("\n===== GESTÃO DE CONSUMO DE ENERGIA =====");
            System.out.println("[1] Cadastrar Unidade Residencial");
            System.out.println("[2] Cadastrar Unidade Comercial");
            System.out.println("[3] Listar Todas as Unidades Consumidoras");
            System.out.println("[4] Buscar Unidade por Código");
            System.out.println("[5] Calcular Faturamento Total de Energia");
            System.out.println("[9] Carregar Dados de Teste");
            System.out.println("[0] Sair");
            System.out.print("Escolha: ");

            opcao = lerInt();

            switch (opcao) {
                case 1:
                    cadastrarResidencial(gerenciador);
                    break;
                case 2:
                    cadastrarComercial(gerenciador);
                    break;
                case 3:
                    gerenciador.listarTodos();
                    break;
                case 4:
                    buscar(gerenciador);
                    break;
                case 5:
                    System.out.printf("Faturamento total estimado: R$ %.2f%n",
                            gerenciador.calcularTotalGeral());
                    break;
                case 9:
                    carregarDadosTeste(gerenciador);
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void cadastrarResidencial(GerenciadorEnergia g) {
        System.out.print("Código: ");
        String codigo = sc.nextLine();
        System.out.print("Titular: ");
        String titular = sc.nextLine();
        System.out.print("Consumo (kWh): ");
        double consumo = lerDouble();
        System.out.print("Possui tarifa social? (s/n): ");
        boolean social = sc.nextLine().trim().equalsIgnoreCase("s");

        try {
            g.adicionar(new UnidadeResidencial(codigo, titular, consumo, social));
            System.out.println("Unidade residencial cadastrada!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void cadastrarComercial(GerenciadorEnergia g) {
        System.out.print("Código: ");
        String codigo = sc.nextLine();
        System.out.print("Titular: ");
        String titular = sc.nextLine();
        System.out.print("Consumo (kWh): ");
        double consumo = lerDouble();
        System.out.print("Taxa de demanda (R$): ");
        double taxa = lerDouble();

        try {
            g.adicionar(new UnidadeComercial(codigo, titular, consumo, taxa));
            System.out.println("Unidade comercial cadastrada!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void buscar(GerenciadorEnergia g) {
        System.out.print("Código a buscar: ");
        String codigo = sc.nextLine();
        UnidadeConsumidora u = g.buscarPorCodigo(codigo);
        if (u == null) {
            System.out.println("Unidade não encontrada.");
        } else {
            System.out.println(u);
        }
    }

    private static void carregarDadosTeste(GerenciadorEnergia g) {
        g.adicionar(new UnidadeResidencial("R001", "Maria Silva", 150, true));
        g.adicionar(new UnidadeResidencial("R002", "João Santos", 300, false));
        g.adicionar(new UnidadeComercial("C001", "Padaria Bom Pão", 800, 120.00));
        g.adicionar(new UnidadeComercial("C002", "Loja Central", 1200, 250.00));
        System.out.println("Dados de teste carregados (2 residenciais e 2 comerciais).");
    }

    private static int lerInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static double lerDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido, digite um número: ");
            }
        }
    }
}
