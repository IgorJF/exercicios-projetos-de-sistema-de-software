package br.projeto.estatistica;

import br.projeto.DadoRegistrado;
import br.projeto.estatistica.auxiliares.ValidadorDadosRegistrados;

import java.util.List;
import java.util.Objects;

public final class MaximoMedidaEstatisticaStrategy implements IMedidaEstatisticaStrategy {

    private final ValidadorDadosRegistrados validadorDadosRegistrados;

    public MaximoMedidaEstatisticaStrategy() {
        this(new ValidadorDadosRegistrados(1));
    }

    public MaximoMedidaEstatisticaStrategy(ValidadorDadosRegistrados validadorDadosRegistrados) {
        this.validadorDadosRegistrados = Objects.requireNonNull(
                validadorDadosRegistrados,
                "O validador de dados registrados deve ser informado."
        );
    }

    @Override
    public double calcular(List<DadoRegistrado> dadosRegistrados) {
        validadorDadosRegistrados.validar(dadosRegistrados);

        double maiorValor = dadosRegistrados.get(0).getValor();

        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            maiorValor = Math.max(maiorValor, dadoRegistrado.getValor());
        }

        return maiorValor;
    }
}
