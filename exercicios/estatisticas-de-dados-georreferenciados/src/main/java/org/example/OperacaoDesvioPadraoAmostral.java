package org.example;

import java.util.List;

public class OperacaoDesvioPadraoAmostral implements IOperacoesEstatisticas{
    private CalculadoraSomaValores calculadoraSomaValores;
    private CalculadoraSomaValoresQuadrado calculadoraSomaValoresQuadrado;

    public OperacaoDesvioPadraoAmostral(){
        this(new CalculadoraSomaValores(), new CalculadoraSomaValoresQuadrado());
    }

    public OperacaoDesvioPadraoAmostral(CalculadoraSomaValores calculadoraSomaValores, CalculadoraSomaValoresQuadrado calculadoraSomaValoresQuadrado){
        if(calculadoraSomaValores == null){
            throw new IllegalArgumentException("Uma calculadora de valores valida deve ser informada.");
        }
        if(calculadoraSomaValoresQuadrado == null){
            throw new IllegalArgumentException("Uma calculadora de valores valida deve ser informada.");
        }
        this.calculadoraSomaValores = calculadoraSomaValores;
        this.calculadoraSomaValoresQuadrado = calculadoraSomaValoresQuadrado;
    }

    @Override
    public double calcular(List<DadoRegistrado> dadosRegistrados) {
        if (dadosRegistrados.size() < 2) {
            throw new IllegalArgumentException("O desvio padrao amostral exige pelo menos dois dados registrados.");
        }
        double quantidadeDeDadosRegistrados = dadosRegistrados.size();
        double somaDosValores = calculadoraSomaValores.calcularSomaValores(dadosRegistrados);
        double somaDosValoresAoQuadrado = calculadoraSomaValoresQuadrado.calcularSomaValoresQuadrado(dadosRegistrados);
        double somaDosValoresElevadaAoQuadrado = Math.pow(somaDosValores, 2);

        double varianciaAmostral = (somaDosValoresAoQuadrado - (somaDosValoresElevadaAoQuadrado / quantidadeDeDadosRegistrados)) /(quantidadeDeDadosRegistrados - 1.0);

        return Math.sqrt(varianciaAmostral);
    }
}
