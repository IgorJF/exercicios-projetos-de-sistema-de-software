package br.ufes.prova20232;

public abstract class RegraHandler {
    private RegraHandler proximaRegra;
    
    /*public void setProximaRegra(RegraHandler proximaRegra){
        this.proximaRegra = proximaRegra;
    }*/ //para mim nao faz sentido ter algo para passar a regra, sendo que todas as regras devem ser validadas, nao eh hierarquia
    
    public abstract boolean autorizar(Transacao transacao);
    public abstract void tratarTransacao(Transacao transacao);
    public abstract String getNomeRegra();
}
