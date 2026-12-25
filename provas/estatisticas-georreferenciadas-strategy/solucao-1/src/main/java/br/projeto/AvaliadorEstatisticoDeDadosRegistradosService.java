package br.projeto;

import br.projeto.estatistica.MedidaEstatisticaStrategy;

import java.util.List;
import java.util.Objects;

public final class AvaliadorEstatisticoDeDadosRegistradosService {

    private MedidaEstatisticaStrategy medidaEstatisticaStrategy;

    public AvaliadorEstatisticoDeDadosRegistradosService(MedidaEstatisticaStrategy medidaEstatisticaStrategy) {
        setMedidaEstatisticaStrategy(medidaEstatisticaStrategy);
    }

    public void setMedidaEstatisticaStrategy(MedidaEstatisticaStrategy medidaEstatisticaStrategy) {
        this.medidaEstatisticaStrategy = Objects.requireNonNull(
                medidaEstatisticaStrategy,
                "A medida estatistica deve ser informada."
        );
    }

    public double calcular(List<DadoRegistrado> dadosRegistrados) {
        return medidaEstatisticaStrategy.calcular(dadosRegistrados);
    }
}
