
package br.ufes.prova20242;

public class CategoriaEssencial extends TipoCategoria{

    @Override
    public Imposto calcular(Produto produto) {
        return new Imposto(0);
    }

    @Override
    public String getNomeCategoria() {
        return "Essencial";
    }

}
