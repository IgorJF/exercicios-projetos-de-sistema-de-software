package org.example;

import java.util.List;

public class OperacaoMinimo implements IOperacoesEstatisticas{
    @Override
    public double calcular(List<DadoRegistrado> dadosRegistrados){
        double menorValor = dadosRegistrados.get(0).getValor();
        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            if (dadoRegistrado.getValor() < menorValor) {
                menorValor = dadoRegistrado.getValor();
            }
        }
        return menorValor;
    }
}
