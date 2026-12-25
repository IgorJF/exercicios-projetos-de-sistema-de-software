package br.ufes.strategy;

import br.ufes.model.Transacao;

public class RegraSaldo implements IRegraStrategy{
    @Override
    public boolean aplicarRegra(Transacao transacao) {
        if(transacao.getSaldoDisponivel() >  transacao.getValor()){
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
        return "RegraSaldo";
    }
}
