package model.imposto;

import java.util.HashMap;
import java.util.Map;

import model.ItemOrcamentavel;
import model.Produto;

public class CalculoICMS implements Imposto {

    private static final Map<String, Double> TABELA_ALIQUOTAS = new HashMap<>();

    static {
        TABELA_ALIQUOTAS.put("SP->RJ", 0.12); // 12%
        TABELA_ALIQUOTAS.put("SP->DF", 0.07); // 7%
        TABELA_ALIQUOTAS.put("SP->MG", 0.12); // 12%
        TABELA_ALIQUOTAS.put("MG->SP", 0.12); // 12%
        TABELA_ALIQUOTAS.put("MG->RJ", 0.12); // 12%
    }

    @Override
    public double calcular(ItemOrcamentavel item) {
        if (item instanceof Produto) {
            Produto produto = (Produto) item;
            String rota = produto.getUfOrigem() + "->" + produto.getUfDestino();
            
            double aliquota = TABELA_ALIQUOTAS.getOrDefault(rota, 0.0);
            
            return produto.getValor() * aliquota;
        }
        return 0.0;
    }
}
