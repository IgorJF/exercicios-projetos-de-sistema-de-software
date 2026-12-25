package br.ufes.strategy;

import br.ufes.model.Transacao;

public class RegraValorMaximo implements IRegraStrategy{
    @Override
    public boolean aplicarRegra(Transacao transacao) {
        if(transacao.getTipo().equals("Comum")){
            if(transacao.getValor() < 1000){
                return true;
            }
        }
        else if(transacao.getTipo().equals("Premium")){
            if(transacao.getValor() < 10000){
                return true;
            }
        }
        return false;
    }

    @Override
    public void salvarAutorizacao(Transacao transacao){
        transacao.adicionarAutorizacao(toString(), aplicarRegra(transacao));
    }

    @Override
    public String toString() {
        return "RegraValorMaximo";
    }
}
