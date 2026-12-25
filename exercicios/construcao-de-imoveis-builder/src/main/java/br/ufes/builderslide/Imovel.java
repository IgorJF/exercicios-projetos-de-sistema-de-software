
package br.ufes.builderslide;

public class Imovel extends Componente{
    public Imovel(String descricao, double area) {
        super(descricao, area);
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public double getArea() {
        return area;
    }

    @Override
    public double getPreco() {
        double precoUnitario = Math.random() * 1000;
        return precoUnitario * area;
    }

}
