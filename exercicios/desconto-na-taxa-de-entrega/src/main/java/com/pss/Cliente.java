package com.pss;

/**
 *
 * @author ana-luiza
 */
public class Cliente {
    private String nome;
    private String tipo;
    private double fidelidade;
    private String logradouro;
    private String bairro;
    private String cidade;
    
    public Cliente(String nome, String tipo, double fidelidade, String logradouro, String bairro, String cidade){
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do cliente é obrigatório.");
        }
        if (fidelidade < 0) {
            throw new IllegalArgumentException("Pontuação de fidelidade não pode ser negativa.");
        }
        this.nome = nome;
        this.tipo = tipo;
        this.fidelidade = fidelidade;
        this.logradouro = logradouro;
        this.bairro = bairro;
        this.cidade = cidade;
    }
    
    public String getNome(){
        return nome;
    }
    
    public String getTipo(){
        return tipo;
    }
    
    public String getLogradouro(){
        return logradouro;
    }
    
    public String getBairro(){
        return bairro;
    }
    
    public String getCidade(){
        return cidade;
    }
    
    public double getFidelidade(){
        return fidelidade;
    }
    
    public void setFidelidade(double fidelidade){
        this.fidelidade = fidelidade;
    }
    
    @Override
    public String toString(){
        return "Nome: " + getNome() + " | Tipo: " + getTipo() + " | Logradouro: " + getLogradouro() + 
            ", Bairro: " + getBairro() + " | Cidade: " + getCidade() + " | Fidelidade: " + getFidelidade();
    } 
}
