package br.ufes.composite;

public class CPU extends Componente{
    private double precoCusto;
    private double lucroMinimo;
    private double lucroMaximo;

    public CPU(double precoCusto, double lucroMinimo, double lucroMaximo){
        this.precoCusto = precoCusto;
        this.lucroMinimo = lucroMinimo;
        this.lucroMaximo = lucroMaximo;
    }

    @Override
    public double getPrecoCusto(){
        return precoCusto;
    }

    @Override
    public double getPrecoLucroMinimo(){
        return lucroMinimo;
    }

    @Override
    public double getPrecoLucroMaximo(){
        return lucroMaximo;
    }
}
