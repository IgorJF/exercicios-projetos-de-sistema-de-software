package br.projeto.estatistica;

import br.projeto.DadoRegistrado;
import br.projeto.estatistica.auxiliares.ValidadorDadosRegistrados;

import java.util.List;
import java.util.Objects;

public final class MinimoMedidaEstatisticaStrategy implements IMedidaEstatisticaStrategy {

    private final ValidadorDadosRegistrados validadorDadosRegistrados;

    public MinimoMedidaEstatisticaStrategy() {
        this(new ValidadorDadosRegistrados(1));
    }

    public MinimoMedidaEstatisticaStrategy(ValidadorDadosRegistrados validadorDadosRegistrados) {
        this.validadorDadosRegistrados = Objects.requireNonNull(
                validadorDadosRegistrados,
                "O validador de dados registrados deve ser informado."
        );
    }

    @Override
    public double calcular(List<DadoRegistrado> dadosRegistrados) {
        validadorDadosRegistrados.validar(dadosRegistrados);

        double menorValor = dadosRegistrados.get(0).getValor();

        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            menorValor = Math.min(menorValor, dadoRegistrado.getValor());
        }

        return menorValor;
    }
}
