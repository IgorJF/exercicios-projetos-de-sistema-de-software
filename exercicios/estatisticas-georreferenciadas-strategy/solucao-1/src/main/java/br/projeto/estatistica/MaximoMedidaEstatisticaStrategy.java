package br.projeto.estatistica;

import br.projeto.DadoRegistrado;

import java.util.List;

public final class MaximoMedidaEstatisticaStrategy extends MedidaEstatisticaStrategy {

    public MaximoMedidaEstatisticaStrategy() {
        super(1);
    }

    @Override
    protected double calcularMedidaEstatistica(List<DadoRegistrado> dadosRegistrados) {
        double maiorValor = dadosRegistrados.get(0).getValor();

        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            maiorValor = Math.max(maiorValor, dadoRegistrado.getValor());
        }

        return maiorValor;
    }
}
