package br.projeto.estatistica;

import br.projeto.DadoRegistrado;
import br.projeto.estatistica.auxiliares.CalculadoraSomaDosValores;
import br.projeto.estatistica.auxiliares.ValidadorDadosRegistrados;

import java.util.List;
import java.util.Objects;

public final class MediaMedidaEstatisticaStrategy implements IMedidaEstatisticaStrategy {

    private final ValidadorDadosRegistrados validadorDadosRegistrados;
    private final CalculadoraSomaDosValores calculadoraSomaDosValores;

    public MediaMedidaEstatisticaStrategy() {
        this(new ValidadorDadosRegistrados(1), new CalculadoraSomaDosValores());
    }

    public MediaMedidaEstatisticaStrategy(
            ValidadorDadosRegistrados validadorDadosRegistrados,
            CalculadoraSomaDosValores calculadoraSomaDosValores
    ) {
        this.validadorDadosRegistrados = Objects.requireNonNull(
                validadorDadosRegistrados,
                "O validador de dados registrados deve ser informado."
        );
        this.calculadoraSomaDosValores = Objects.requireNonNull(
                calculadoraSomaDosValores,
                "A calculadora da soma dos valores deve ser informada."
        );
    }

    @Override
    public double calcular(List<DadoRegistrado> dadosRegistrados) {
        validadorDadosRegistrados.validar(dadosRegistrados);

        double somaDosValores = calculadoraSomaDosValores.calcular(dadosRegistrados);

        return somaDosValores / dadosRegistrados.size();
    }
}
