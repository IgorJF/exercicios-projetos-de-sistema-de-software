package br.projeto.estatistica;

import br.projeto.DadoRegistrado;

import java.util.List;

public final class MediaMedidaEstatisticaStrategy extends MedidaEstatisticaStrategy {

    public MediaMedidaEstatisticaStrategy() {
        super(1);
    }

    @Override
    protected double calcularMedidaEstatistica(List<DadoRegistrado> dadosRegistrados) {
        double somaDosValores = calcularSomaDosValores(dadosRegistrados);

        return somaDosValores / dadosRegistrados.size();
    }
}
