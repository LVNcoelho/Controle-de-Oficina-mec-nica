package controle;

import modelo.Cliente;
import modelo.Veiculo;

public class Principal {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   SISTEMA DE CONTROLE DE OFICINA   ");
        System.out.println("=========================================\n");

        // Instanciando objeto Cliente
        Cliente cliente = new Cliente(
            "123.456.789-00",
            "Carlos Eduardo Silva",
            "Rua das Oficinas, 100",
            "(91) 98765-4321",
            "carlos.silva@email.com"
        );

        // Instanciando objeto Veiculo
        Veiculo veiculo = new Veiculo(
            "ABC-1234",
            "Civic 2.0 EXL",
            2021,
            "Honda",
            "Preto"
        );

        // Exibindo dados e simulando a entrada na manutenção
        cliente.exibirInformacoes();
        System.out.println();
        veiculo.exibirInformacoes();

        System.out.println("\n-----------------------------------------");
        System.out.println("Status: Entrada de veículo na manutenção autorizada!");
        System.out.println("-----------------------------------------");
    }
}