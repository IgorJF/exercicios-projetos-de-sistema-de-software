
package br.ufes.decoratorslide;

public abstract class AmbienteDecorator extends Elemento{
    protected double precoAmbiente;
    protected double areaAmbiente;
    protected String descricaoAmbiente;
    protected Elemento elementoDecorado;

    public AmbienteDecorator(Elemento elemento, double areaAmbiente, double precoAmbiente, String descricaoAmbiente) {
        this.elementoDecorado = elemento;
        this.areaAmbiente = areaAmbiente;
        this.precoAmbiente = precoAmbiente;
        this.descricaoAmbiente = descricaoAmbiente;
    }

    @Override
    public double calcularPreco() {
        return precoAmbiente;
    }

    @Override
    public double calcularArea() {
        return areaAmbiente;
    }

    @Override
    public String toString() {
        return "Ambiente{" + "precoAmbiente=" + precoAmbiente + ", areaAmbiente=" + areaAmbiente + ", descricaoAmbiente=" + descricaoAmbiente + '}';
    }
}
