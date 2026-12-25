package br.ufes.prova20261;

import br.ufes.model.Conta;
import br.ufes.model.Transacao;
import br.ufes.service.VerificaTransacoesService;
import java.util.ArrayList;
import java.util.List;

public class Prova20261 {

    public static void main(String[] args) {
        Conta contaComum = new Conta("Comum", 1200, false);
        Conta contaPremium = new Conta("Premium", 24000, false);
        Conta contaBloqueada = new Conta("Comum", 7000, true);

        Transacao transacao1 = new Transacao(contaComum, 400);
        Transacao transacao2 = new Transacao(contaPremium, 3000);
        Transacao transacao3 = new Transacao(contaPremium, 50000);
        Transacao transacao4 = new Transacao(contaPremium, 12000);
        Transacao transacao5 = new Transacao(contaBloqueada, 1000);

        List<Transacao> transacoes = new ArrayList<>();
        transacoes.add(transacao1);
        transacoes.add(transacao2);
        transacoes.add(transacao3);
        transacoes.add(transacao4);
        transacoes.add(transacao5);

        VerificaTransacoesService verificadorDeTransacoes = new VerificaTransacoesService();

        for (Transacao transacao : transacoes) {
            try {
                verificadorDeTransacoes.verificarRegrasTransacao(transacao);
            } catch (RuntimeException rte) {
                System.out.println(rte);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        
        System.out.println("--------------------------------------------");
        
        //todas as transacoes
        for (Transacao transacao : transacoes) {
            System.out.println(transacao);
        }
        
        System.out.println("--------------------------------------------");
        
        //apenas transacoes aprovadas
        for (Transacao transacao : transacoes) {
            if(transacao.isAprovada()){
                System.out.println(transacao);
            }
        }
    }
}
