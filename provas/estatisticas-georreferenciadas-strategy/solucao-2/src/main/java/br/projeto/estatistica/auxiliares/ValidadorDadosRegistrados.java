package br.projeto.estatistica.auxiliares;

import br.projeto.DadoRegistrado;

import java.util.List;
import java.util.Objects;

public final class ValidadorDadosRegistrados {

    private final int quantidadeMinimaDeDadosRegistrados;

    public ValidadorDadosRegistrados(int quantidadeMinimaDeDadosRegistrados) {
        if (quantidadeMinimaDeDadosRegistrados < 1) {
            throw new IllegalArgumentException("A quantidade minima de dados registrados deve ser maior que zero.");
        }

        this.quantidadeMinimaDeDadosRegistrados = quantidadeMinimaDeDadosRegistrados;
    }

    public void validar(List<DadoRegistrado> dadosRegistrados) {
        Objects.requireNonNull(dadosRegistrados, "A lista de dados registrados deve ser informada.");

        if (dadosRegistrados.size() < quantidadeMinimaDeDadosRegistrados) {
            throw new IllegalArgumentException("A quantidade de dados registrados e insuficiente para esta medida estatistica.");
        }

        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            Objects.requireNonNull(dadoRegistrado, "A lista de dados registrados nao pode conter elementos nulos.");
        }
    }
}
