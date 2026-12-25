package org.example;

import java.util.List;

public class OperacaoMaximo implements IOperacoesEstatisticas{
    @Override
    public double calcular(List<DadoRegistrado> dadosRegistrados){
        double maiorValor = dadosRegistrados.get(0).getValor();
        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            if (dadoRegistrado.getValor() > maiorValor) {
                maiorValor = dadoRegistrado.getValor();
            }
        }
        return maiorValor;
    }
}
