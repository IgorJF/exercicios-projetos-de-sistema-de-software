
package br.ufes.service;

import br.ufes.model.Transacao;
import br.ufes.strategy.IRegraStrategy;
import br.ufes.strategy.RegraBloqueioJudicial;
import br.ufes.strategy.RegraSaldo;
import br.ufes.strategy.RegraValorMaximo;
import java.util.ArrayList;
import java.util.List;

public class VerificaTransacoesService {
    private List<IRegraStrategy> regras;
    
    public VerificaTransacoesService(){
        regras = new ArrayList<>();
        regras.add(new RegraSaldo());
        regras.add(new RegraBloqueioJudicial());
        regras.add(new RegraValorMaximo());
    }
    
    public void verificarRegrasTransacao(Transacao transacao){
        for(IRegraStrategy regra : regras){
            boolean autorizacaoRegra = regra.aplicarRegra(transacao);
            if(autorizacaoRegra){
                regra.salvarAutorizacao(transacao);
            }
            else{
                regra.salvarAutorizacao(transacao);
                throw new RuntimeException("Transacao " + transacao.getValor() + " negada por conta da regra " + regra);
            }
        }
    }
}
