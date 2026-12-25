package org.example;

import java.util.ArrayList;
import java.util.Objects;
import java.util.List;

public final class AvaliadorEstatisticoDeDadosRegistradosService {
    private VerficadorValidadeDados verificadorValidadeDados;
    private IOperacoesEstatisticas operacaoEstatistica;

    public AvaliadorEstatisticoDeDadosRegistradosService(IOperacoesEstatisticas operacaoEstatistica) {
        verificadorValidadeDados = new VerficadorValidadeDados();
        setOperacaoEstatistica(operacaoEstatistica);
    }

    public void setOperacaoEstatistica(IOperacoesEstatisticas operacaoEstatistica) {
        this.operacaoEstatistica = Objects.requireNonNull(operacaoEstatistica, "A medida estatistica deve ser informada."
        );
    }

    public double calcular(List<DadoRegistrado> dadosRegistrados) {
        Objects.requireNonNull(dadosRegistrados, "A lista de dados registrados deve ser informada.");

        List<DadoRegistrado> dadosRegistradosValidados = verificadorValidadeDados.verificarDados(dadosRegistrados);

        return operacaoEstatistica.calcular(dadosRegistradosValidados);
    }
}
