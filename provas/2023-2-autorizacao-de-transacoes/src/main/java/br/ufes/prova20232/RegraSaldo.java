
package br.ufes.prova20232;

public class RegraSaldo extends RegraHandler{

    @Override
    public boolean autorizar(Transacao transacao) {
        return transacao.getSaldoDisponivel() > transacao.getValor();
    }

    @Override
    public void tratarTransacao(Transacao transacao) {
        transacao.adicionarAutorizacao(getNomeRegra(), autorizar(transacao));
    }

    @Override
    public String getNomeRegra() {
        return "Regra Saldo";
    }

}
