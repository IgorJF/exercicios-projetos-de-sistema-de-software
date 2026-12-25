package br.ufes.autorizacao.model;

public class Conta {

    private String tipo;
    private double saldoDisponivel;
    private boolean bloqueioJudicial;

    public Conta(String tipo, double saldoDisponivel, boolean bloqueioJudicial) {
        this.tipo = tipo;
        this.saldoDisponivel = saldoDisponivel;
        this.bloqueioJudicial = bloqueioJudicial;
    }

    public String getTipo() {
        return tipo;
    }

    public double getSaldoDisponivel() {
        return saldoDisponivel;
    }

    public boolean isBloqueioJudicial() {
        return bloqueioJudicial;
    }

    @Override
    public String toString() {
        return "Conta{tipo='" + tipo + "', saldoDisponivel=" + saldoDisponivel + ", bloqueioJudicial=" + bloqueioJudicial + "}";
    }
}
