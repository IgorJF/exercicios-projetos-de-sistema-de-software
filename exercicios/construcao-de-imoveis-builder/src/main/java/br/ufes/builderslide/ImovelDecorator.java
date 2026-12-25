
package br.ufes.builderslide;

public abstract class ImovelDecorator extends Componente{
    protected Componente componenteDecorado;
    
    public ImovelDecorator(String descricao, double area, Componente componenteDecorado) {
        super(descricao, area);
        this.componenteDecorado = componenteDecorado;
    }

  

}
