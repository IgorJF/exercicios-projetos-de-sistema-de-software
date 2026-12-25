package br.projeto.estatistica;

import br.projeto.DadoRegistrado;

import java.util.List;

public interface IMedidaEstatisticaStrategy {

    double calcular(List<DadoRegistrado> dadosRegistrados);
}
