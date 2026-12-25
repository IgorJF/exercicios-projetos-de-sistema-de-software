package br.ufes.state;

public abstract class PortaState {
    protected Porta porta;

    public PortaState(Porta porta) {
        this.porta = porta;
    }
    
    public void abrir(){
        throw new RuntimeException("Porta nao pode ser aberta nesse estado");
    }
    
    public void fechar(){
        throw new RuntimeException("Porta nao pode ser fechada nesse estado");
    }
    
    public void trancar(){
        throw new RuntimeException("Porta nao pode ser trancada nesse estado");
    }
    
    public void destrancar(){
        throw new RuntimeException("Porta nao pode ser destrancar nesse estado");
    }

    public abstract String getEstado();
}
