package br.ufes.strategy;

import br.ufes.model.Transacao;

public class RegraBloqueioJudicial implements IRegraStrategy{
    @Override
    public boolean aplicarRegra(Transacao transacao) {
        if(!transacao.isBloqueioJudicial()){
            return true;
        }
        return false;
    }

    @Override
    public void salvarAutorizacao(Transacao transacao){
        transacao.adicionarAutorizacao(toString(), aplicarRegra(transacao));
    }

    @Override
    public String toString() {
        return "RegraBloqueioJudicial";
    }
}
