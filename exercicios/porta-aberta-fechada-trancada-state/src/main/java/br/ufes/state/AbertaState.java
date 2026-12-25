
package br.ufes.state;

public class AbertaState extends PortaState{

    public AbertaState(Porta porta) {
        super(porta);
    }
    
    @Override
    public void fechar(){
        System.out.println("Fechando porta");
        porta.setEstado(new FechadaState(porta));
    }

    @Override
    public String getEstado() {
        return "Aberta";
    }

}
