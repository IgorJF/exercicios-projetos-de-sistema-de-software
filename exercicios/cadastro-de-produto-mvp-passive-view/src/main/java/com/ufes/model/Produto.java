/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ufes.model;

/**
 *
 * @author igor.j.ferraz
 */
public class Produto {
    private String nome;
    private double precoUnitario;

    public Produto(String nome, double precoUnitario) {
        if(nome == null || nome.isBlank() || nome.isEmpty()){
            throw new IllegalArgumentException("Informa um nome valido para o produto");
        }
        if(precoUnitario <= 0 || precoUnitario == Double.NaN){
            throw new IllegalArgumentException("O preco deve ser maior que zero");
        }
        this.nome = nome;
        this.precoUnitario = precoUnitario;
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    @Override
    public String toString() {
        return "Produto{nome = " + this.nome + ", preco = " + precoUnitario + "}"; 
    }
    
    
}
