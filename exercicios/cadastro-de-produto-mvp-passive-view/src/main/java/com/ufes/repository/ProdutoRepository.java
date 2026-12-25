/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ufes.repository;

import com.ufes.model.Produto;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author igor.j.ferraz
 */
public class ProdutoRepository implements IProdutoRepository {
    private List<Produto> produtos;
    
    public ProdutoRepository(){
        produtos = new ArrayList<>();
    }
    
    @Override
    public void salvar(Produto produto){
        if(produto == null){
            throw new IllegalArgumentException("Informa um produto valido");
        }
        existe(produto.getNome());
        produtos.add(produto);
    }
    
    private void existe(String nomeProduto){
        for(Produto produto : produtos){
            if(produto.getNome().equalsIgnoreCase(nomeProduto)){
                throw new RuntimeException("O produto " + nomeProduto + " ja existe");
            }
        }
    }
}
