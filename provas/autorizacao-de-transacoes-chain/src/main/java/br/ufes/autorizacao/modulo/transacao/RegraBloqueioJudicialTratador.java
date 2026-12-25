package br.ufes.autorizacao.modulo.transacao;

import br.ufes.autorizacao.model.Transacao;

public class RegraBloqueioJudicialTratador implements RegraAutorizacaoTratador {

    @Override
    public boolean seAplica(Transacao transacao) {
        return transacao != null;
    }

    @Override
    public void processar(Transacao transacao) {
        boolean aprovada = !transacao.isBloqueioJudicial();
        transacao.adicionarAutorizacao("Regra de Bloqueio Judicial", aprovada);
    }
}
