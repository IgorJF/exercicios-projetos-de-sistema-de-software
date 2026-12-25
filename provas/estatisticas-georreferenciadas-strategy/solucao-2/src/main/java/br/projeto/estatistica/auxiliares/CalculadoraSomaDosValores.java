package br.projeto.estatistica.auxiliares;

import br.projeto.DadoRegistrado;

import java.util.List;

public final class CalculadoraSomaDosValores {

    public double calcular(List<DadoRegistrado> dadosRegistrados) {
        double somaDosValores = 0.0;

        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            somaDosValores = somaDosValores + dadoRegistrado.getValor();
        }

        return somaDosValores;
    }
}
