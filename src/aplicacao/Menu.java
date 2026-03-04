package aplicacao;

import java.util.Scanner;

public class Menu {

    private final Scanner scanner = new Scanner(System.in);

    public int exibirMenu() {

        System.out.println("=== CONVERSOR DE MOEDAS ===");
        System.out.println("1 - USD para BRL");
        System.out.println("2 - BRL para USD");
        System.out.println("3 - USD para EUR");
        System.out.println("4 - EUR para USD");
        System.out.println("5 - BRL para EUR");
        System.out.println("6 - EUR para BRL");

        System.out.print("Escolha uma opção: ");
        return scanner.nextInt();
    }

    public double solicitarValor() {
        System.out.print("Digite o valor a converter: ");
        return scanner.nextDouble();
    }
}