package com.pss;

/**
 *
 * @author ana-luiza
 */
public class Item {
    private String nome;
    private int quantidade;
    private double valorUnitario;
    private String tipo;
    
    public Item(String nome, int quantidade, double valorUnitario, String tipo){
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do item não pode ser vazio.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        if (valorUnitario < 0) {
            throw new IllegalArgumentException("O valor unitário não pode ser negativo.");
        }
        this.nome = nome;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        this.tipo = tipo;
    }
    
    public double getValorTotal(){
        return valorUnitario * quantidade;
    }
    
    public String getTipo(){ 
        return tipo;
    }
    
    @Override
    public String toString(){
        return "Nome " + nome + " | Qtde: " + quantidade + " | Valor uni = " + valorUnitario +
            " | Tipo: " + getTipo() + " | Valor total = " + getValorTotal();
    } 
}
