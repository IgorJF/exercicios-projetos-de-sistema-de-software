
package br.ufes.prova20232;

import java.util.ArrayList;
import java.util.List;

public class TratadorRegrasService {
    private List<RegraHandler> regras = new ArrayList<>();
    
    public TratadorRegrasService(){
        regras.add(new RegraSaldo());
        regras.add(new RegraValorMaximo());
        regras.add(new RegraBloqueioJudicial());
        
        //regra.setProximaRegra(regraValorMaximo);
        //regraValorMaximo.setProximaRegra(regraBloqueio);
    }
    
    public void tratarTransacao(Transacao transacao){
        for(RegraHandler regra : regras){
            regra.tratarTransacao(transacao);
        }
    }
    
    public void tratarTransacoes(List<Transacao> transacoes){
        for(Transacao transacao : transacoes){
            for(RegraHandler regra : regras){
                regra.tratarTransacao(transacao);
            }
        }
    }
}
