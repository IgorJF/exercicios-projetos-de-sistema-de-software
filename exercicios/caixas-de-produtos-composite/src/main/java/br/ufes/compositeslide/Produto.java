
package br.ufes.compositeslide;

public class Produto implements ProdutoComposite {
    private String descricao;
    private double preco;

    public Produto(String descricao, double preco) {
        this.descricao = descricao;
        this.preco = preco;
    }
    
    @Override
    public double calcularPreco(){
        return preco;
    }

    @Override
    public String toString() {
        return "Produto{" + "descricao=" + descricao + ", preco=" + preco + '}';
    }
}
