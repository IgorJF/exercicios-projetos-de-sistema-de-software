package br.ufes.computador.builder;

import br.ufes.computador.model.Todo;

public class Diretor {
    public Todo build(ComputadorBuilder builder) {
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
