package model.imposto;

import java.util.List;

import model.ItemOrcamentavel;
import model.Produto;

public class CalculadoraDePrecoFinal {

    public void calcular(ItemOrcamentavel item, List<Imposto> impostos, double margemLucroPercentual) {
        System.out.println("----------------------------------------------");
        
        if (item instanceof Produto) {
             System.out.println("CÁLCULO DE PREÇO FINAL PARA PRODUTO");
        } else {
             System.out.println("CÁLCULO DE PREÇO FINAL PARA SERVIÇO");
        }

        double custoBase = item.getValorBase();
        System.out.printf("Custo Base: R$ %.2f\n", custoBase);

        double totalImpostos = 0;
        System.out.println("Impostos Aplicados:");
        for (Imposto imposto : impostos) {
            double valorImposto = imposto.calcular(item);
            if (valorImposto > 0) {
                 System.out.printf("- %s: R$ %.2f\n", imposto.getClass().getSimpleName().replace("Calculo", ""), valorImposto);
                 totalImpostos += valorImposto;
            }
        }
        
        double subtotal = custoBase + totalImpostos;
        System.out.printf("Subtotal (Custo + Impostos): R$ %.2f\n", subtotal);
        
        double valorMargemLucro = subtotal * margemLucroPercentual;
        System.out.printf("Margem de Lucro (%.0f%%): R$ %.2f\n", margemLucroPercentual * 100, valorMargemLucro);
        
        double precoFinal = subtotal + valorMargemLucro;
        System.out.printf("PREÇO FINAL: R$ %.2f\n", precoFinal);
        System.out.println("----------------------------------------------\n");
    }
}
