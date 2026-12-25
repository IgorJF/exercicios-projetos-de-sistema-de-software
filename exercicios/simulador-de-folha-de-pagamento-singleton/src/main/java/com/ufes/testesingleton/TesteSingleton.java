package com.ufes.testesingleton;

public class TesteSingleton {

    public static void main(String[] args) {
        try{
            SimuladorFolhaPagamentoService folha = SimuladorFolhaPagamentoService.getInstancia();
            System.out.println(folha.simular(420));
            SimuladorFolhaPagamentoService folha2 = SimuladorFolhaPagamentoService.getInstancia();
            System.out.println(folha2.simular(300));
        } catch(IllegalArgumentException ill){
            System.out.println("Erro: " + ill);
        } catch(Exception e){
            System.out.println("Erro: " + e);
        }
    }
}
