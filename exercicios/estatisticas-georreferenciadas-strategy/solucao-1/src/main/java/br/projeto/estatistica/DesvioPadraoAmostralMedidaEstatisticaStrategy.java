package br.projeto.estatistica;

import br.projeto.DadoRegistrado;

import java.util.List;

public final class DesvioPadraoAmostralMedidaEstatisticaStrategy extends MedidaEstatisticaStrategy {

    public DesvioPadraoAmostralMedidaEstatisticaStrategy() {
        super(2);
    }

    @Override
    protected double calcularMedidaEstatistica(List<DadoRegistrado> dadosRegistrados) {
        double quantidadeDeDadosRegistrados = dadosRegistrados.size();
        double somaDosValores = calcularSomaDosValores(dadosRegistrados);
        double somaDosQuadradosDosValores = calcularSomaDosQuadradosDosValores(dadosRegistrados);
        double somaDosValoresElevadaAoQuadrado = somaDosValores * somaDosValores;

        double varianciaAmostral = (somaDosQuadradosDosValores - (somaDosValoresElevadaAoQuadrado / quantidadeDeDadosRegistrados))
                / (quantidadeDeDadosRegistrados - 1.0);

        return Math.sqrt(varianciaAmostral);
    }
}
