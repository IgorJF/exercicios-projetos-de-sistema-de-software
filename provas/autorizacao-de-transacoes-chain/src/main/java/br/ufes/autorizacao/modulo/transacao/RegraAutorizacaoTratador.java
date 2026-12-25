package br.ufes.autorizacao.modulo.transacao;

import br.ufes.autorizacao.model.Transacao;

public interface RegraAutorizacaoTratador {

    boolean seAplica(Transacao transacao);

    void processar(Transacao transacao);
}
