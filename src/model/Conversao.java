package model;

public class Conversao {

    private final String moedaOrigem;
    private final String moedaDestino;
    private final double valor;
    private final double taxa;

    public Conversao(String moedaOrigem, String moedaDestino, double valor, double taxa) {
        this.moedaOrigem = moedaOrigem;
        this.moedaDestino = moedaDestino;
        this.valor = valor;
        this.taxa = taxa;
    }

    public double calcularResultado() {
        return valor * taxa;
    }

    public String getMoedaDestino() {
        return moedaDestino;
    }
}