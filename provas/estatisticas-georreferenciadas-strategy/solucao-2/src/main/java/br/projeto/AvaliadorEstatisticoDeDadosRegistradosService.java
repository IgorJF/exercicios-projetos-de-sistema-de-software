package br.projeto;

import br.projeto.estatistica.IMedidaEstatisticaStrategy;

import java.util.List;
import java.util.Objects;

public final class AvaliadorEstatisticoDeDadosRegistradosService {

    private IMedidaEstatisticaStrategy medidaEstatisticaStrategy;

    public AvaliadorEstatisticoDeDadosRegistradosService(IMedidaEstatisticaStrategy medidaEstatisticaStrategy) {
        setMedidaEstatisticaStrategy(medidaEstatisticaStrategy);
    }

    public void setMedidaEstatisticaStrategy(IMedidaEstatisticaStrategy medidaEstatisticaStrategy) {
        this.medidaEstatisticaStrategy = Objects.requireNonNull(
                medidaEstatisticaStrategy,
                "A medida estatistica deve ser informada."
        );
    }

    public double calcular(List<DadoRegistrado> dadosRegistrados) {
        return medidaEstatisticaStrategy.calcular(dadosRegistrados);
    }
}
