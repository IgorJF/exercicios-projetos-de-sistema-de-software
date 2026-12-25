
package br.ufes.prova20232;

public class RegraBloqueioJudicial extends RegraHandler{

    @Override
    public boolean autorizar(Transacao transacao) {
        return !transacao.isBloqueioJudicial();
    }

    @Override
    public void tratarTransacao(Transacao transacao) {
        transacao.adicionarAutorizacao(getNomeRegra(), autorizar(transacao));
    }

    @Override
    public String getNomeRegra() {
        return "Regra Bloqueio Judicial";
    }
}
