package br.ufes.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Transacao {
    private Conta conta;
    private double valor;
    private LocalDateTime horario;
    private List<Autorizacao> autorizacoes = new ArrayList<>();
    
    public Transacao(Conta conta, double valor) {
        this.conta = conta;
        this.valor = valor;
        this.horario = LocalDateTime.now();
    }
    
    public void adicionarAutorizacao(String nomeRegra, boolean aprovada) {
        autorizacoes.add(new Autorizacao(nomeRegra, aprovada));
    }
    
    public boolean isBloqueioJudicial() {
        return conta.isBloqueioJudicial();
    }
    
    public boolean isAprovada() {
        for (Autorizacao autorizacao : autorizacoes) {
            if (autorizacao.getDataHora().toLocalDate().equals(this.horario.toLocalDate()) && !autorizacao.isAprovada()){
                return false;
            }
        }
        return true;
    }
    
    public double getSaldoDisponivel() {
        return conta.getSaldoDisponivel();
    }
    
    public String getTipo() {
        return conta.getTipo();
    }
    
    public double getValor() {
        return valor;
    }
    
    public LocalDateTime getHorario() {
        return horario;
    }
    
    public List<Autorizacao> getAutorizacoes() {
        return autorizacoes;
    }
    
    @Override
    public String toString() {
        return "Transacao{conta=" + conta + ", valor=" + valor + ", horario=" + horario + ", autorizacoes=" + autorizacoes + "}";
    }
}


