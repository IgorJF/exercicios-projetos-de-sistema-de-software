package br.ufes.strategy;

public class Strategy {

    public static void main(String[] args) {
       IFormaEntrega entregaNormal = new EntregaNormal();
       IFormaEntrega entregaEconomica = new EntregaEconomica();
       IFormaEntrega entregaExpressa = new EntregaExpressa();
       
       CalculadoraCustoEnvioService calculadoraCustoEnvio = new CalculadoraCustoEnvioService(entregaNormal);
       
       System.out.println("Normal: " + calculadoraCustoEnvio.calcular(10, 10));
       
       calculadoraCustoEnvio.setFormaEntrega(entregaEconomica);
       System.out.println("Economica: " + calculadoraCustoEnvio.calcular(10, 10));
       
       calculadoraCustoEnvio.setFormaEntrega(entregaExpressa);
       System.out.println("Expressa: " + calculadoraCustoEnvio.calcular(10, 10));
    }
}
