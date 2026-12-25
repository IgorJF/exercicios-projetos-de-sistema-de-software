package br.ufes.state;

public class FechadaState extends PortaState{

    public FechadaState(Porta porta) {
        super(porta);
    }
    @Override
    public void abrir(){
        System.out.println("Abrindo porta");
        porta.setEstado(new AbertaState(porta));
    }
    
    @Override
    public void trancar(){
        System.out.println("Trancado porta");
        porta.setEstado(new TrancadaState(porta));
    }

    @Override
    public String getEstado() {
        return "Fechada";
    }
}
