package view;

import java.util.Arrays;
import java.util.List;

import model.Produto;
import model.Servico;
import model.imposto.CalculadoraDePrecoFinal;
import model.imposto.CalculoICMS;
import model.imposto.CalculoIPI;
import model.imposto.CalculoISS;
import model.imposto.Imposto;

public class Main {
    public static void main(String[] args) {
        Imposto ipi = new CalculoIPI();
        Imposto icms = new CalculoICMS();
        Imposto iss = new CalculoISS();
        
        CalculadoraDePrecoFinal calculadora = new CalculadoraDePrecoFinal();

        Produto produto = new Produto(1000.00, 100.00, 50.00, "SP", "RJ");
        List<Imposto> impostosProduto = Arrays.asList(ipi, icms, iss);
        double margemLucroProduto = 0.25;

        calculadora.calcular(produto, impostosProduto, margemLucroProduto);

        Servico servico = new Servico(500.00, 0.05);
        List<Imposto> impostosServico = Arrays.asList(ipi, icms, iss);
        double margemLucroServico = 0.40;

        calculadora.calcular(servico, impostosServico, margemLucroServico);
    }
}