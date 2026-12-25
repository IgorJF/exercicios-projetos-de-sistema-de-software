package br.ufes.autorizacao;

import br.ufes.autorizacao.model.Conta;
import br.ufes.autorizacao.model.Transacao;
import br.ufes.autorizacao.modulo.transacao.AutorizacaoTransacaoService;

import java.util.ArrayList;
import java.util.List;

public class Principal {

    public static void main(String[] args) {
        AutorizacaoTransacaoService autorizacaoTransacaoService = new AutorizacaoTransacaoService();
        List<Transacao> listaTransacoes = new ArrayList<>();

        // Teste 1: Transação Comum Aprovada
        Conta conta1 = new Conta("Comum", 1500.00, false);
        Transacao transacao1 = new Transacao(conta1, 800.00);
        listaTransacoes.add(transacao1);

        // Teste 2: Transação Comum Reprovada por Valor Máximo
        Conta conta2 = new Conta("Comum", 1500.00, false);
        Transacao transacao2 = new Transacao(conta2, 1200.00);
        listaTransacoes.add(transacao2);

        // Teste 3: Transação Premium Reprovada por Saldo
        Conta conta3 = new Conta("Premium", 5000.00, false);
        Transacao transacao3 = new Transacao(conta3, 6000.00);
        listaTransacoes.add(transacao3);

        // Teste 4: Transação Premium Reprovada por Bloqueio Judicial
        Conta conta4 = new Conta("Premium", 15000.00, true);
        Transacao transacao4 = new Transacao(conta4, 5000.00);
        listaTransacoes.add(transacao4);

        autorizacaoTransacaoService.processar(listaTransacoes);

        for (Transacao transacao : listaTransacoes) {
            System.out.println("OBJETO TRANSACAO: " + transacao);
        }
    }
}
