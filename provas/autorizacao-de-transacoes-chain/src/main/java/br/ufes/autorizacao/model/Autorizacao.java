package br.ufes.autorizacao.model;

import java.time.LocalDateTime;

public class Autorizacao {

    private String nomeRegra;
    private LocalDateTime dataHora;
    private boolean aprovada;

    public Autorizacao(String nomeRegra, boolean aprovada) {
        this.nomeRegra = nomeRegra;
        this.dataHora = LocalDateTime.now();
        this.aprovada = aprovada;
    }

    public String getNomeRegra() {
        return nomeRegra;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public boolean isAprovada() {
        return aprovada;
    }

    @Override
    public String toString() {
        return "Autorizacao{nomeRegra='" + nomeRegra + "', dataHora=" + dataHora + ", aprovada=" + aprovada + "}";
    }
}
