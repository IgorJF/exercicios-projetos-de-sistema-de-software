
package br.ufes.state;

public class TrancadaState extends PortaState{

    public TrancadaState(Porta porta) {
        super(porta);
    }
    @Override
    public void destrancar(){
        System.out.println("Destrancando porta");
        porta.setEstado(new FechadaState(porta));
    }

    @Override
    public String getEstado() {
        return "Trancada";
    }

}
