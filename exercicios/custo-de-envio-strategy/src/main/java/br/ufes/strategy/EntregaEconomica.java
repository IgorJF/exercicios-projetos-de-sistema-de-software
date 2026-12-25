
package br.ufes.strategy;

public class EntregaEconomica implements IFormaEntrega {
    @Override
    public double calcularCusto(double peso, double distancia) {
        return peso*distancia*0.1;
    }
}
