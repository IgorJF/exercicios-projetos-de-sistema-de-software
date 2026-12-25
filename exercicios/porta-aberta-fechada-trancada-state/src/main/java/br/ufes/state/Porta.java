package br.ufes.state;

public class Porta {
    private String localizacao;
    private PortaState estado;

    public Porta(String localizacao) {
        this.localizacao = localizacao;
        this.estado = new FechadaState(this);
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public PortaState getEstado() {
        return estado;
    }

    public void setEstado(PortaState estado) {
        this.estado = estado;
    }    
    
    public void abrir(){
        estado.abrir();
    }
    
    public void trancar(){
        estado.trancar();
    }
    
    public void fechar(){
        estado.fechar();
    }
    
    public void destrancar(){
        estado.destrancar();
    }
}
