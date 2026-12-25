
package br.ufes.compositeslide;

import java.util.ArrayList;
import java.util.List;

public class Caixa implements ProdutoComposite{
    private List<ProdutoComposite> produtos;

    public Caixa() {
        produtos = new ArrayList<>();
    }    

    @Override
    public double calcularPreco() {
        double precoTotal = 0;
        for(ProdutoComposite produto : produtos){
            precoTotal = precoTotal + produto.calcularPreco();
        }
        return precoTotal;
    }
    
    public void adicionar(ProdutoComposite produto){
        produtos.add(produto);
    }
    
    public void remover(ProdutoComposite produto){
        produtos.remove(produto);
    }

    @Override
    public String toString() {
        return "Caixa{" + "produtos=" + produtos + '}';
    }
}
