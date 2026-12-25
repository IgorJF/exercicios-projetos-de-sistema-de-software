package br.projeto.estatistica;

import br.projeto.DadoRegistrado;

import java.util.List;
import java.util.Objects;

public abstract class MedidaEstatisticaStrategy {

    private final int quantidadeMinimaDeDadosRegistrados;

    protected MedidaEstatisticaStrategy(int quantidadeMinimaDeDadosRegistrados) {
        if (quantidadeMinimaDeDadosRegistrados < 1) {
            throw new IllegalArgumentException("A quantidade minima de dados registrados deve ser maior que zero.");
        }

        this.quantidadeMinimaDeDadosRegistrados = quantidadeMinimaDeDadosRegistrados;
    }

    public final double calcular(List<DadoRegistrado> dadosRegistrados) {
        validarDadosRegistrados(dadosRegistrados);

        return calcularMedidaEstatistica(dadosRegistrados);
    }

    protected abstract double calcularMedidaEstatistica(List<DadoRegistrado> dadosRegistrados);

    private void validarDadosRegistrados(List<DadoRegistrado> dadosRegistrados) {
        Objects.requireNonNull(dadosRegistrados, "A lista de dados registrados deve ser informada.");

        if (dadosRegistrados.size() < quantidadeMinimaDeDadosRegistrados) {
            throw new IllegalArgumentException("A quantidade de dados registrados e insuficiente para esta medida estatistica.");
        }

        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            Objects.requireNonNull(dadoRegistrado, "A lista de dados registrados nao pode conter elementos nulos.");
        }
    }

    protected final double calcularSomaDosValores(List<DadoRegistrado> dadosRegistrados) {
        double somaDosValores = 0.0;

        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            somaDosValores = somaDosValores + dadoRegistrado.getValor();
        }

        return somaDosValores;
    }

    protected final double calcularSomaDosQuadradosDosValores(List<DadoRegistrado> dadosRegistrados) {
        double somaDosQuadradosDosValores = 0.0;

        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            double valor = dadoRegistrado.getValor();
            somaDosQuadradosDosValores = somaDosQuadradosDosValores + valor * valor;
        }

        return somaDosQuadradosDosValores;
    }
}
