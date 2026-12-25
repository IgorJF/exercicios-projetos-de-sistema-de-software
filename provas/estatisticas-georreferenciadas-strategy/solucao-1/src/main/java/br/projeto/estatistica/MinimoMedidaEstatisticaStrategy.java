package br.projeto.estatistica;

import br.projeto.DadoRegistrado;

import java.util.List;

public final class MinimoMedidaEstatisticaStrategy extends MedidaEstatisticaStrategy {

    public MinimoMedidaEstatisticaStrategy() {
        super(1);
    }

    @Override
    protected double calcularMedidaEstatistica(List<DadoRegistrado> dadosRegistrados) {
        double menorValor = dadosRegistrados.get(0).getValor();

        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            menorValor = Math.min(menorValor, dadoRegistrado.getValor());
        }

        return menorValor;
    }
}
