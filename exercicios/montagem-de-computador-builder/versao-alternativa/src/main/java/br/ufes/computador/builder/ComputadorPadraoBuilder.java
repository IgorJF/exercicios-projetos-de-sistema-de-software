package br.ufes.computador.builder;

import br.ufes.computador.model.Peca;
import br.ufes.computador.model.Todo;

public class ComputadorPadraoBuilder extends ComputadorBuilder {

    public void criaComputador() {
        computador = new Todo(120.00, "PC Escritório");

    }

    public void adicionaGabinete() {
        this.gabinete = new  Todo(220.00, "Gabinete Micro-ATX Slim");
        computador.adicionar(gabinete);
    }

    public void adicionaPlacaMae() {
        this.placaMae = new Todo(620.00, "Placa-mãe B660M");
        this.gabinete.adicionar(placaMae);
    }

    public void adicionaProcessador() {

        this.placaMae.adicionar(new Peca(690.00, "Processador Intel Core i3-12100"));
    }

    public void adicionaMemoria() {
        this.placaMae.adicionar(new Peca(260.00, "Memória RAM 16GB DDR4"));
    }

    public void adicionaArmazenamento() {
        this.placaMae.adicionar(new Peca(240.00, "SSD NVMe 500GB"));
    }

    public void adicionaOutros() {
        this.computador.adicionar(new Peca(720.00, "Monitor IPS 23,8 Full HD"));
        this.computador.adicionar(new Peca(85.00, "Teclado USB ABNT2"));
        this.computador.adicionar(new Peca(55.00, "Mouse Óptico USB"));
    }
}
