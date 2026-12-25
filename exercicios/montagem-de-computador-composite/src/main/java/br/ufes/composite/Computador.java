package br.ufes.composite;

import java.util.ArrayList;
import java.util.List;

public class Computador extends Componente{
    private List<Componente> componentes = new ArrayList<>();

    public void addComponente(Componente componente){
        this.componentes.add(componente);
    }

    public void removeComponente(Componente componente){
        this.componentes.remove(componente);
    }

    @Override
    public double getPrecoCusto(){
        double total = 0;
        for(Componente c : componentes){
            total += c.getPrecoCusto();
        }
        return total;
    }

    @Override
    public double getPrecoLucroMinimo(){
        double total = 0;
        for(Componente c : componentes){
            total += c.getPrecoLucroMinimo();
        }
        return total;
    }

    @Override
    public double getPrecoLucroMaximo(){
        double total = 0;
        for(Componente c : componentes){
            total += c.getPrecoLucroMaximo();
        }
        return total;
    }
}
