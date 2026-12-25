
package br.ufes.strategy;

public class CalculadoraCustoEnvioService {
    private IFormaEntrega formaEntrega;

    public CalculadoraCustoEnvioService(IFormaEntrega formaEntrega) {
        setFormaEntrega(formaEntrega);
    }
    
    public double calcular(double peso, double distancia){
        if(peso < 0){
            throw new IllegalArgumentException("Peso nao pode ser negativo");
        }
        if(distancia < 0){
            throw new IllegalArgumentException("Distancia nao pode ser negativo");
        }
        return formaEntrega.calcularCusto(peso, distancia);
    }
    
    public void setFormaEntrega(IFormaEntrega formaEntrega){
        this.formaEntrega = formaEntrega;
    }
}
