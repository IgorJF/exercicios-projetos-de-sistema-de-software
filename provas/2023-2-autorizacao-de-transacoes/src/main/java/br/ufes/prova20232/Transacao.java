package br.ufes.prova20232;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Transacao {
    private double valor;
    private Conta conta;
    private List<Autorizacao> autorizacoes = new ArrayList<>();

    public Transacao(double valor, Conta conta) {
        this.valor = valor;
        this.conta = conta;
    }
    
    public void adicionarAutorizacao(String nomeRegra, boolean aprovada){
        autorizacoes.add(new Autorizacao(nomeRegra, aprovada));
    }
    
    public LocalDateTime getHorario(){
        return LocalDateTime.now();
    }

    public double getValor() {
        return valor;
    }

    public List<Autorizacao> getAutorizacoes() {
        return autorizacoes;
    }
    
    public String getTipoConta() {
        return conta.getTipoConta();
    }

    public double getSaldoDisponivel() {
        return conta.getSaldoDisponivel();
    }

    public boolean isBloqueioJudicial() {
        return conta.isBloqueioJudicial();
    }
    
    public boolean isAprovada(){
        for (Autorizacao autorizacao : autorizacoes) {
            if (!autorizacao.isAprovada()) {
                return false;
            }
        }
        return true;
    }
}
