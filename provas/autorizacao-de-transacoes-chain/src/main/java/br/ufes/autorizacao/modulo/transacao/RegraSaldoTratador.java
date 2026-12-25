package br.ufes.autorizacao.modulo.transacao;

import br.ufes.autorizacao.model.Transacao;

public class RegraSaldoTratador implements RegraAutorizacaoTratador {

    @Override
    public boolean seAplica(Transacao transacao) {
        return transacao != null
                && Double.isFinite(transacao.getValor())
                && Double.isFinite(transacao.getSaldoDisponivel());
    }

    @Override
    public void processar(Transacao transacao) {
        boolean aprovada = transacao.getSaldoDisponivel() >= transacao.getValor();
        transacao.adicionarAutorizacao("Regra de Saldo", aprovada);
    }
}
