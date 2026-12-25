
package br.ufes.builderslide;

public abstract class Componente {
    protected String descricao;
    protected double area;

    public Componente(String descricao, double area) {
    this.descricao = descricao;
    this.area = area;
    }

    public abstract String getDescricao();

    public abstract double getArea();

    public abstract double getPreco();

    @Override
    public String toString() {
        return "Descrição do imovel: " + getDescricao()
        + "\nÁrea total (m2): " + getArea()
        + "\nPreço total: R$ " + getPreco();
    }
}
