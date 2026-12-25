/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ufes.presenter;

import com.ufes.model.Produto;
import com.ufes.repository.IProdutoRepository;
import com.ufes.view.ProdutoView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author igor.j.ferraz
 */
public class ProdutoPresenter{
    private ProdutoView view;
    private Produto produto;
    private IProdutoRepository repository;
    
    public ProdutoPresenter(IProdutoRepository repository){
        this.repository = repository;
        view = new ProdutoView();
        configuraView(); 
    }

    private void configuraView() {
        view.setVisible(false); //isso eh feito para que a tela nao aparece antes da hora
        limparConteudoView();
        view.getBtnFechar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    fechar();
                } catch(Exception ex){
                    JOptionPane.showMessageDialog(view, "Falha: " + ex.getMessage());
                }
            }
        });
        view.getBtnSalvar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    salvar();
                } catch(Exception ex){
                    JOptionPane.showMessageDialog(view, "Falha: " + ex.getMessage());
                }
            }
        });
        view.setVisible(true);
    }
    
    private void fechar(){
        view.dispose();
    }
    
    private void salvar(){
        String nomeProduto = view.getTxtNomeProduto().getText(); 
        double precoUnitario = Double.NaN;
        try{
            precoUnitario = Double.parseDouble(view.getTxtPrecoUnitario().getText());
        } catch(Exception e){
            throw new RuntimeException("Informe um numero no padrao 99.99");
        }
        
        this.produto = new Produto(nomeProduto, precoUnitario);
        repository.salvar(produto);
        JOptionPane.showMessageDialog(view, "Produto: " + produto.getNome() + " salvo com sucesso");
        limparConteudoView();
    }
    
    private void limparConteudoView(){
        view.getTxtNomeProduto().setText("");
        view.getTxtPrecoUnitario().setText("");
    }
}
