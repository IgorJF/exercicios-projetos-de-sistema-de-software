package br.projeto.estatistica.auxiliares;

import br.projeto.DadoRegistrado;

import java.util.List;

public final class CalculadoraSomaDosQuadradosDosValores {

    public double calcular(List<DadoRegistrado> dadosRegistrados) {
        double somaDosQuadradosDosValores = 0.0;

        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            double valor = dadoRegistrado.getValor();
            somaDosQuadradosDosValores = somaDosQuadradosDosValores + valor * valor;
        }

        return somaDosQuadradosDosValores;
    }
}
