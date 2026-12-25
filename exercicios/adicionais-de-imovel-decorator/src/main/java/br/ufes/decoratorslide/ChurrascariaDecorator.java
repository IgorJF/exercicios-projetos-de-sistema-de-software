
package br.ufes.decoratorslide;

public class ChurrascariaDecorator extends AmbienteDecorator {

    public ChurrascariaDecorator(Elemento elemento, double areaAmbiente, double precoAmbiente, String descricaoAmbiente) {
        super(elemento, areaAmbiente, precoAmbiente, descricaoAmbiente);
    }

    @Override
    public double calcularPreco() {
        return elementoDecorado.calcularPreco() + precoAmbiente;
    }
    
    @Override
    public double calcularArea() {
        return elementoDecorado.calcularArea() + areaAmbiente;
    }
}
