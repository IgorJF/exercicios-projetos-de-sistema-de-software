package org.example;

import java.util.List;

public class OperacaoMedia implements IOperacoesEstatisticas{
    private CalculadoraSomaValores calculadoraSomaValores;

    public OperacaoMedia(){
        this(new CalculadoraSomaValores());
    }

    public OperacaoMedia(CalculadoraSomaValores calculadoraSomaValores){
        if(calculadoraSomaValores == null){
            throw new IllegalArgumentException("Uma calculadora de valores valida deve ser informada.");
        }
        this.calculadoraSomaValores = calculadoraSomaValores;
    }

    @Override
    public double calcular(List<DadoRegistrado> dadosRegistrados){
        double somaDados = calculadoraSomaValores.calcularSomaValores(dadosRegistrados);
        return somaDados/dadosRegistrados.size();
    }
}
