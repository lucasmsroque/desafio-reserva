import java.util.Scanner;

/**
 * Sistema de controle de reservas de um hotel (console).
 */
public class SistemaReservas {

    private static final int CAPACIDADE = 10;

    private static final Reserva[] reservas = new Reserva[CAPACIDADE];
    private static int quantidade = 0;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    novaReserva();
                    break;
                case 2:
                    listarReservas();
                    break;
                case 3:
                    buscarPorNome();
                    break;
                case 4:
                    ordenarPorDias();
                    break;
                case 5:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Escolha de 1 a 5.");
            }
        } while (opcao != 5);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===== RESERVAS DO HOTEL =====");
        System.out.println("1 - Nova reserva");
        System.out.println("2 - Listar reservas");
        System.out.println("3 - Buscar reserva por nome do hóspede");
        System.out.println("4 - Ordenar por número de dias (decrescente)");
        System.out.println("5 - Sair");
    }

    // ---------- Operações do menu ----------

    private static void novaReserva() {
        if (quantidade == CAPACIDADE) {
            System.out.println("Não há espaço para novas reservas.");
            return;
        }

        String nome = lerTexto("Nome do hóspede: ");
        String tipo = lerTexto("Tipo do quarto (Standard, Luxo, Presidencial): ");

        int dias = lerInteiro("Número de dias: ");
        while (dias < 1) {
            System.out.println("O número de dias deve ser no mínimo 1.");
            dias = lerInteiro("Número de dias: ");
        }

        double diaria = lerDecimal("Valor da diária: ");
        while (diaria <= 0) {
            System.out.println("O valor da diária deve ser maior que zero.");
            diaria = lerDecimal("Valor da diária: ");
        }

        reservas[quantidade] = new Reserva(nome, tipo, dias, diaria);
        quantidade++;
        System.out.println("Reserva cadastrada com sucesso!");
    }

    private static void listarReservas() {
        if (quantidade == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        for (int i = 0; i < quantidade; i++) {
            System.out.println(reservas[i]); // chama toString() automaticamente
        }
    }

    private static void buscarPorNome() {
        if (quantidade == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        String termo = lerTexto("Nome (ou parte do nome): ").toLowerCase();
        boolean encontrou = false;

        for (int i = 0; i < quantidade; i++) {
            if (reservas[i].getNomeHospede().toLowerCase().contains(termo)) {
                System.out.println(reservas[i]);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma reserva encontrada.");
        }
    }

    // Bubble sort: maior número de dias primeiro
    private static void ordenarPorDias() {
        if (quantidade == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        for (int i = 0; i < quantidade - 1; i++) {
            for (int j = 0; j < quantidade - 1 - i; j++) {
                if (reservas[j].getNumeroDias() < reservas[j + 1].getNumeroDias()) {
                    Reserva temporaria = reservas[j];
                    reservas[j] = reservas[j + 1];
                    reservas[j + 1] = temporaria;
                }
            }
        }

        System.out.println("Reservas ordenadas:");
        listarReservas();
    }

    // ---------- Leitura de dados ----------

    // Não aceita texto vazio
    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        String texto = scanner.nextLine().trim();

        while (texto.isEmpty()) {
            System.out.print("Campo obrigatório. " + mensagem);
            texto = scanner.nextLine().trim();
        }
        return texto;
    }

    // Lê sempre a linha inteira, evitando o problema do nextInt() seguido de nextLine()
    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    // Aceita tanto 150.50 quanto 150,50
    private static double lerDecimal(String mensagem) {
        while (true) {
            try {
                double valor = Double.parseDouble(lerTexto(mensagem).replace(",", "."));
                if (Double.isFinite(valor)) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem abaixo
            }
            System.out.println("Digite um valor numérico válido.");
        }
    }
}
