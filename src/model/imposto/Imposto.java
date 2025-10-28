package model.imposto;

import model.ItemOrcamentavel;

public interface Imposto {
    double calcular(ItemOrcamentavel item);
}