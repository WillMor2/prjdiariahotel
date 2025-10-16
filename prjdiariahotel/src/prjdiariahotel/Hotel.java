package prjdiariahotel;

import java.util.Scanner;

public class Hotel {

    public static void main(String[] args) {
        Scanner cliente = new Scanner(System.in);

        double valorDaDiaria = 150;
        double valorGanhoHotel = 0;
        double taxaPorDiaria;

        // Primeiro mostra a pergunta, depois lê a quantidade
        System.out.print("Quantos clientes a fechar conta? ");
        int qtdClientes = cliente.nextInt();
        cliente.nextLine(); // consome o Enter deixado pelo nextInt()

        for (int i = 1; i <= qtdClientes; i++) {
            System.out.println("\n--- Cliente " + i + " ---");

            System.out.print("Informe o nome do cliente: ");
            String nome = cliente.nextLine();

            System.out.print("Digite o número de diárias: ");
            int diarias = cliente.nextInt();
            cliente.nextLine(); // consome o Enter

            // Define a taxa conforme o número de diárias
            if (diarias < 15) {
                taxaPorDiaria = 8.0;
            } else if (diarias == 15) {
                taxaPorDiaria = 6.3;
            } else {
                taxaPorDiaria = 5.0;
            }

            // Calcula o valor total
            double valorPorDiariaComTaxa = valorDaDiaria + taxaPorDiaria;
            double contaCliente = diarias * valorPorDiariaComTaxa;

            // Soma ao total do hotel
            valorGanhoHotel += contaCliente;

            // Exibe os resultados
            System.out.println("\nNome do cliente: " + nome);
            System.out.println("Diárias: " + diarias);
            System.out.println("Valor da diária: R$ " + valorDaDiaria);
            System.out.println("Taxa por diária: R$ " + taxaPorDiaria);
            System.out.println("Valor por diária com taxa: R$ " + valorPorDiariaComTaxa);
            System.out.println("Total a pagar: R$ " + contaCliente);
        }

        // Total final do hotel
        System.out.println("\n===== TOTAL GANHO PELO HOTEL =====");
        System.out.println("Total: R$ " + valorGanhoHotel);

        cliente.close();
    }
}
