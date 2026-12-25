package br.ufes.computador.builder;

import br.ufes.computador.model.Todo;

public abstract class ComputadorBuilder {
    protected Todo computador;
    protected Todo gabinete;
    protected Todo placaMae;
    
    public abstract void criaComputador();
    public abstract void adicionaGabinete();
    public abstract void adicionaPlacaMae();
    public abstract void adicionaProcessador();
    public abstract void adicionaMemoria();
    public abstract void adicionaArmazenamento();
    public abstract void adicionaOutros();

    public final Todo getComputador() {
        return computador;
    }
}
