package com.ufes.testesingleton;

public class SimuladorFolhaPagamentoService {
    private static SimuladorFolhaPagamentoService instancia = null;
    private double valorFolha = 100;
    
    private SimuladorFolhaPagamentoService(){}
    
    public static SimuladorFolhaPagamentoService getInstancia(){
        if(instancia == null){
            instancia = new SimuladorFolhaPagamentoService();
        }
        return instancia;
    }
    
    public double simular(double valor){
        double num = Math.random() * 100;
        System.out.println(num);
        if(num <= 30){
            throw new IllegalArgumentException("Falha bobo");
        }
        valorFolha = valorFolha + valor;
        return valorFolha;
    }
}
