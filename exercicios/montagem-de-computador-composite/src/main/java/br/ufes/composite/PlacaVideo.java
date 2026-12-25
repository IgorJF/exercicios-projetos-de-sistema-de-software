package br.ufes.composite;

public class PlacaVideo extends Componente{
    private double precoCusto;
    private double lucroMinimo;
    private double lucroMaximo;
    private AceleradorGrafico aceleradorGrafico;

    public PlacaVideo(double precoCusto, double lucroMinimo, double lucroMaximo, AceleradorGrafico aceleradorGrafico){
        this.precoCusto = precoCusto;
        this.lucroMinimo = lucroMinimo;
        this.lucroMaximo = lucroMaximo;
        this.aceleradorGrafico = aceleradorGrafico;
    }

    @Override
    public double getPrecoCusto(){
        double total = this.precoCusto;
        if(this.aceleradorGrafico != null){
            total += this.aceleradorGrafico.getPrecoCusto();
        }
        return total;
    }

    @Override
    public double getPrecoLucroMinimo(){
        double total = this.lucroMinimo;
        if(this.aceleradorGrafico != null){
            total += this.aceleradorGrafico.getPrecoLucroMinimo();
        }
        return total;
    }

    @Override
    public double getPrecoLucroMaximo(){
        double total = this.lucroMaximo;
        if(this.aceleradorGrafico != null){
            total += this.aceleradorGrafico.getPrecoLucroMaximo();
        }
        return total;
    }

    public AceleradorGrafico getAceleradorGrafico(){
        return this.aceleradorGrafico;
    }

    public void setAceleradorGrafico(AceleradorGrafico aceleradorGrafico){
        this.aceleradorGrafico = aceleradorGrafico;
    }
}
