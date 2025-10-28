package model;

public class Produto implements ItemOrcamentavel {
    private final double valor;
    private final double frete;
    private final double seguro;
    private final String ufOrigem;
    private final String ufDestino;

    public Produto(double valor, double frete, double seguro, String ufOrigem, String ufDestino) {
        this.valor = valor;
        this.frete = frete;
        this.seguro = seguro;
        this.ufOrigem = ufOrigem;
        this.ufDestino = ufDestino;
    }

    // Métodos Get para encapsulamento
    public double getValor() {
        return valor;
    }

    public double getFrete() {
        return frete;
    }

    public double getSeguro() {
        return seguro;
    }

    public String getUfOrigem() {
        return ufOrigem;
    }

    public String getUfDestino() {
        return ufDestino;
    }

    // Usado pelo IPI
    public double getBaseCalculoIPI() {
        return this.valor + this.frete + this.seguro;
    }
    
    @Override
    public double getValorBase() {
        return this.valor;
    }
}