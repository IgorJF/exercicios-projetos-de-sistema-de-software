package org.example;

import java.util.List;

public class CalculadoraSomaValoresQuadrado {
    public double calcularSomaValoresQuadrado(List<DadoRegistrado> dadosRegistrados){
        double somaDosValores = 0;
        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            somaDosValores = somaDosValores + Math.pow(dadoRegistrado.getValor(), 2);
        }
        return somaDosValores;
    }
}
