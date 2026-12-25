package org.example;

import java.util.List;

public class CalculadoraSomaValores {
    public double calcularSomaValores(List<DadoRegistrado> dadosRegistrados){
        double somaDosValores = 0;
        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            somaDosValores = somaDosValores + dadoRegistrado.getValor();
        }
        return somaDosValores;
    }
}
