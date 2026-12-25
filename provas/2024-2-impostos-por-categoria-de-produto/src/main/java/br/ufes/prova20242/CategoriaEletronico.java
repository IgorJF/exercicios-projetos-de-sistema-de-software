
package br.ufes.prova20242;

public class CategoriaEletronico extends TipoCategoria{

    @Override
    public Imposto calcular(Produto produto) {
        double valorImposto = produto.getPreco() * 0.15;
        if(produto.getNome().equals("Computador") || produto.getNome().equals("Notebook")){
            return new Imposto(0);
        }
        else if(produto.getPreco() > 3000){
            return new Imposto(valorImposto + (produto.getPreco() * 0.05));
        }
        else{
            return new Imposto(valorImposto);
        }
    }

    @Override
    public String getNomeCategoria() {
        return "Eletronico";
    }
}
