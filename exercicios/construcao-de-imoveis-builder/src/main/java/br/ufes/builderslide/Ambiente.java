
package br.ufes.builderslide;

public class Ambiente extends ImovelDecorator {

    public Ambiente(String descricao, double area, Componente componenteDecorado) {
        super(descricao, area, componenteDecorado);
    }
    
    @Override
    public String getDescricao() {
        if (componenteDecorado == null) return descricao;
        return this.componenteDecorado.getDescricao() + ", " + descricao;
    }
    
    @Override
    public double getArea() {
        if (componenteDecorado == null) return area;
        return this.componenteDecorado.getArea() + area;
    }

    @Override
    public double getPreco() {
        double precoUnitario = Math.random() * 1000;
        if (componenteDecorado == null) return area * precoUnitario;
        return this.componenteDecorado.getArea() + area * precoUnitario;
    }
}