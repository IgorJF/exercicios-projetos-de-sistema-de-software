package br.ufes.computador.builder;

import br.ufes.computador.model.Peca;
import br.ufes.computador.model.Todo;

public class ComputadorPadraoBuilder extends ComputadorBuilder {
    public void criaComputador() {
        computador = new Todo(120.00, "PC Escritório");
    }

    public void adicionaGabinete() {
        computador.adicionar(new Todo(220.00, "Gabinete Micro-ATX Slim"));
    }

    public void adicionaPlacaMae() {
        Todo gabinete = (Todo) computador.getComponentes().get(0);
        gabinete.adicionar(new Todo(620.00, "Placa-mãe B660M"));
    }

    public void adicionaProcessador() {
        Todo gabinete = (Todo) computador.getComponentes().get(0);
        Todo placaMae = (Todo) gabinete.getComponentes().get(0);

        placaMae.adicionar(new Peca(690.00, "Processador Intel Core i3-12100"));
    }

    public void adicionaMemoria() {
        Todo gabinete = (Todo) computador.getComponentes().get(0);
        Todo placaMae = (Todo) gabinete.getComponentes().get(0);
        placaMae.adicionar(new Peca(260.00, "Memória RAM 16GB DDR4"));
    }

    public void adicionaArmazenamento() {
        Todo gabinete = (Todo) computador.getComponentes().get(0);
        Todo placaMae = (Todo) gabinete.getComponentes().get(0);
        placaMae.adicionar(new Peca(240.00, "SSD NVMe 500GB"));
    }

    public void adicionaOutros() {
        Todo gabinete = (Todo) computador.getComponentes().get(0);
        gabinete.adicionar(new Peca(230.00, "Fonte 400W"));
        gabinete.adicionar(new Peca(65.00, "Cooler Box"));
        computador.adicionar(new Peca(720.00, "Monitor IPS 23,8 Full HD"));
        computador.adicionar(new Peca(85.00, "Teclado USB ABNT2"));
        computador.adicionar(new Peca(55.00, "Mouse Óptico USB"));
    }
}
