package br.ufes.chain;

public abstract class Suporte {
    protected Suporte proximoSuporte;

    public void setProximo(Suporte proximoSuporte) {
       this.proximoSuporte = proximoSuporte;
    }

    public abstract void tratarSolicitacao(Solicitacao solicitacao);
}
