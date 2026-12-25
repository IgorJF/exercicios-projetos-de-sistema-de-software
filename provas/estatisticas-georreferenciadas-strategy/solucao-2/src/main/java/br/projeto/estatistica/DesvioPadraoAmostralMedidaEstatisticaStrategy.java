package br.projeto.estatistica;

import br.projeto.DadoRegistrado;
import br.projeto.estatistica.auxiliares.CalculadoraSomaDosQuadradosDosValores;
import br.projeto.estatistica.auxiliares.CalculadoraSomaDosValores;
import br.projeto.estatistica.auxiliares.ValidadorDadosRegistrados;

import java.util.List;
import java.util.Objects;

public final class DesvioPadraoAmostralMedidaEstatisticaStrategy implements IMedidaEstatisticaStrategy {

    private final ValidadorDadosRegistrados validadorDadosRegistrados;
    private final CalculadoraSomaDosValores calculadoraSomaDosValores;
    private final CalculadoraSomaDosQuadradosDosValores calculadoraSomaDosQuadradosDosValores;

    public DesvioPadraoAmostralMedidaEstatisticaStrategy() {
        this(
                new ValidadorDadosRegistrados(2),
                new CalculadoraSomaDosValores(),
                new CalculadoraSomaDosQuadradosDosValores()
        );
    }

    public DesvioPadraoAmostralMedidaEstatisticaStrategy(
            ValidadorDadosRegistrados validadorDadosRegistrados,
            CalculadoraSomaDosValores calculadoraSomaDosValores,
            CalculadoraSomaDosQuadradosDosValores calculadoraSomaDosQuadradosDosValores
    ) {
        this.validadorDadosRegistrados = Objects.requireNonNull(
                validadorDadosRegistrados,
                "O validador de dados registrados deve ser informado."
        );
        this.calculadoraSomaDosValores = Objects.requireNonNull(
                calculadoraSomaDosValores,
                "A calculadora da soma dos valores deve ser informada."
        );
        this.calculadoraSomaDosQuadradosDosValores = Objects.requireNonNull(
                calculadoraSomaDosQuadradosDosValores,
                "A calculadora da soma dos quadrados dos valores deve ser informada."
        );
    }

    @Override
    public double calcular(List<DadoRegistrado> dadosRegistrados) {
        validadorDadosRegistrados.validar(dadosRegistrados);

        double quantidadeDeDadosRegistrados = dadosRegistrados.size();
        double somaDosValores = calculadoraSomaDosValores.calcular(dadosRegistrados);
        double somaDosQuadradosDosValores = calculadoraSomaDosQuadradosDosValores.calcular(dadosRegistrados);
        double somaDosValoresElevadaAoQuadrado = somaDosValores * somaDosValores;

        double varianciaAmostral = (somaDosQuadradosDosValores - (somaDosValoresElevadaAoQuadrado / quantidadeDeDadosRegistrados))
                / (quantidadeDeDadosRegistrados - 1.0);

        return Math.sqrt(varianciaAmostral);
    }
}
