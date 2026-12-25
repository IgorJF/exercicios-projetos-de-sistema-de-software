package br.ufes.strategy;

import br.ufes.model.Transacao;

public interface IRegraStrategy {
    boolean aplicarRegra(Transacao transacao);
    void salvarAutorizacao(Transacao transacao);
}
