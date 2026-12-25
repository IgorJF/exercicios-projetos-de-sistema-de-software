package br.ufes.prova20232;

import java.util.ArrayList;
import java.util.List;

public class Prova20232 {
    public static void main(String[] args) {
        Conta conta1 = new Conta("Comum" , 2000, false);
        Conta conta2 = new Conta("Comum" , 2000, true);
        Conta conta3 = new Conta("Premium" , 19000, false);
        
        Transacao transacao1 = new Transacao(200, conta1);
        Transacao transacao2 = new Transacao(1500, conta1);
        Transacao transacao3 = new Transacao(200, conta2);
        Transacao transacao4 = new Transacao(11000, conta3);
        Transacao transacao5 = new Transacao(8000, conta3);
        
        List<Transacao> transacoes = new ArrayList<>();
        
        transacoes.add(transacao1);
        transacoes.add(transacao2);
        transacoes.add(transacao3);
        transacoes.add(transacao4);
        transacoes.add(transacao5);
        
        TratadorRegrasService tratadorRegras = new TratadorRegrasService();
        
        tratadorRegras.tratarTransacoes(transacoes);
        
        for(Transacao transacao : transacoes){
            if(transacao.isAprovada()){
                System.out.println("Transacao aprovada");
            }
            else{
                System.out.println("Transacao nao aprovada");
            }
        }
    }
}
