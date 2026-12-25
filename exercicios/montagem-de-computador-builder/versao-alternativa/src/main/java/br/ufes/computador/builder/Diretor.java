package br.ufes.computador.builder;

import br.ufes.computador.model.Todo;

import java.util.Objects;

public class Diretor {
    public Todo build(ComputadorBuilder builder) {
        Objects.requireNonNull(builder, "Informe uma instância de ComputadorBuilder válida");
        builder.criaComputador();
        builder.adicionaGabinete();
        builder.adicionaPlacaMae();
        builder.adicionaProcessador();
        builder.adicionaMemoria();
        builder.adicionaArmazenamento();
        builder.adicionaOutros();
        return builder.getComputador();
    }
}
