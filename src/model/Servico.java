package model;

public class Servico implements ItemOrcamentavel {
    private final double valor;
    private final double aliquotaIssMunicipal;

    public Servico(double valor, double aliquotaIssMunicipal) {
        this.valor = valor;
        this.aliquotaIssMunicipal = aliquotaIssMunicipal;
    }

    public double getValor() {
        return valor;
    }

    public double getAliquotaIssMunicipal() {
        return aliquotaIssMunicipal;
    }
    
    @Override
    public double getValorBase() {
        return this.valor;
    }
}
