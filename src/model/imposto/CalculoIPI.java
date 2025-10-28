package model.imposto;

import model.ItemOrcamentavel;
import model.Produto;

public class CalculoIPI implements Imposto {
    private static final double ALIQUOTA_IPI = 0.15;

    @Override
    public double calcular(ItemOrcamentavel item) {
        if (item instanceof Produto) {
            Produto produto = (Produto) item;
            double baseCalculo = produto.getBaseCalculoIPI();
            return baseCalculo * ALIQUOTA_IPI;
        }
        return 0.0;
    }
}
