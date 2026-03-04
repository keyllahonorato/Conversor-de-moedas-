package app;

import aplicacao.Menu;
import model.Conversao;
import servico.ServicoCambio;

public class Main {

    public static void main(String[] args) {

        Menu menu = new Menu();
        ServicoCambio servico = new ServicoCambio();

        try {

            int opcao = menu.exibirMenu();
            double valor = menu.solicitarValor();

            String origem = "";
            String destino = "";

            switch (opcao) {
                case 1 -> { origem = "USD"; destino = "BRL"; }
                case 2 -> { origem = "BRL"; destino = "USD"; }
                case 3 -> { origem = "USD"; destino = "EUR"; }
                case 4 -> { origem = "EUR"; destino = "USD"; }
                case 5 -> { origem = "BRL"; destino = "EUR"; }
                case 6 -> { origem = "EUR"; destino = "BRL"; }
                default -> {
                    System.out.println("Opção inválida!");
                    return;
                }
            }

            double taxa = servico.obterTaxa(origem, destino);

            Conversao conversao = new Conversao(origem, destino, valor, taxa);

            System.out.printf("Valor convertido: %.2f %s%n",
                    conversao.calcularResultado(),
                    conversao.getMoedaDestino());

        } catch (Exception e) {
            System.out.println("Erro ao acessar API: " + e.getMessage());
        }
    }
}