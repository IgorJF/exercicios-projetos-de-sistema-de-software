package br.ufes.state;

public class State {
    public static void main(String[] args) {
        Porta porta = new Porta("A");
        
        System.out.println(porta.getEstado().getEstado());
        
        porta.abrir();
        System.out.println(porta.getEstado().getEstado());
        
        porta.fechar();
        System.out.println(porta.getEstado().getEstado());
        
        porta.trancar();
        System.out.println(porta.getEstado().getEstado());
        
        porta.destrancar();
        System.out.println(porta.getEstado().getEstado());
    }
}
