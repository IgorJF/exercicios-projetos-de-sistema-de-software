
package br.ufes.prova20242;

public class CategoriaLuxo extends TipoCategoria{

    @Override
    public Imposto calcular(Produto produto) {
        double valorImposto = (produto.getPreco() * 0.2) + 100.0;
        if(produto.getPreco() > 5000){
            return new Imposto(valorImposto);
        }
        else{
            return new Imposto(0);
        }
    }

    @Override
    public String getNomeCategoria() {
        return "Luxo";
    }
}
