package model.imposto;

import model.ItemOrcamentavel;
import model.Servico;

public class CalculoISS implements Imposto {
    @Override
    public double calcular(ItemOrcamentavel item) {
        if (item instanceof Servico) {
            Servico servico = (Servico) item;
            return servico.getValor() * servico.getAliquotaIssMunicipal();
        }
        return 0.0;
    }
}
