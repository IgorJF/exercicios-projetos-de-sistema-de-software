package br.ufes.prova20232;

public class Conta {
    private String tipoConta;
    private double saldoDisponivel;
    private boolean bloqueioJudicial;

    public Conta(String tipoConta, double saldoDisponivel, boolean bloqueioJudicial) {
        this.tipoConta = tipoConta;
        this.saldoDisponivel = saldoDisponivel;
        this.bloqueioJudicial = bloqueioJudicial;
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public double getSaldoDisponivel() {
        return saldoDisponivel;
    }

    public boolean isBloqueioJudicial() {
        return bloqueioJudicial;
    }
}
