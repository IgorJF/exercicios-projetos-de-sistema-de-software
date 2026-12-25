package br.ufes.prova20232;

import java.time.LocalDateTime;

public class Autorizacao {
    private String nomeRegra;
    private boolean aprovada;

    public Autorizacao(String nomeRegra, boolean aprovada) {
        this.nomeRegra = nomeRegra;
        this.aprovada = aprovada;
    }

    public String getNomeRegra() {
        return nomeRegra;
    }

    public boolean isAprovada() {
        return aprovada;
    }

    public LocalDateTime getDataHora(){
        return LocalDateTime.now();
    }
    
}
