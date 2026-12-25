
package br.ufes.prova20232;

public class RegraValorMaximo extends RegraHandler{
    private static final double VALOR_MAXIMO_COMUM = 1000;
    private static final double VALOR_MAXIMO_PREMIUM = 10000;
    
    @Override
    public boolean autorizar(Transacao transacao) {
        String tipoConta = transacao.getTipoConta();
        if(tipoConta.equals("Comum")){
            return transacao.getValor() < VALOR_MAXIMO_COMUM;
        }
        else if(tipoConta.equals("Premium")){
            return transacao.getValor() < VALOR_MAXIMO_PREMIUM;
        }
        return false;
    }

    @Override
    public void tratarTransacao(Transacao transacao) {
        transacao.adicionarAutorizacao(getNomeRegra(), autorizar(transacao));
    }

    @Override
    public String getNomeRegra() {
        return "Regra Valor Maximo";
    }
}
