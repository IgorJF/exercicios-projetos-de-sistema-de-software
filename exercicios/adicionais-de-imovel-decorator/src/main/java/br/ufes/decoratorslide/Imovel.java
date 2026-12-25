
package br.ufes.decoratorslide;

import java.util.ArrayList;
import java.util.List;

public class Imovel extends Elemento {
    private String descricao;
    private double area = 50;
    private double preco = 100000;
    private List<AmbienteDecorator> ambientes;
    

    public Imovel(String descricao) {
        this.descricao = descricao;
        this.ambientes = new ArrayList<>();
    }
    
    @Override
    public double calcularPreco(){
        return preco;
    }
    
    @Override
    public double calcularArea(){
        return area;
    }

    public List<AmbienteDecorator> getAmbientes() {
        return ambientes;
    }

    @Override
    public String toString() {
        return "Imovel{" + "descricao=" + descricao + ", area=" + area + ", preco=" + preco + ", ambientes=" + ambientes + '}';
    }
}
