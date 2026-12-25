
package br.ufes.computador.builder;

import br.ufes.computador.model.Peca;
import br.ufes.computador.model.Todo;

public class ComputadorGamerBuilder extends ComputadorBuilder {
    public void criaComputador() {
        computador = new Todo(250.00, "PC Gamer");
    }

    public void adicionaGabinete() {
        computador.adicionar(new Todo(450.00, "Gabinete Gamer Mid Tower"));
    }

    public void adicionaPlacaMae() {
        Todo gabinete = (Todo) computador.getComponentes().get(0);
        gabinete.adicionar(new Todo(1680.00, "Placa-mãe Z790 ATX DDR5"));
    }

    public void adicionaProcessador() {
        Todo gabinete = (Todo) computador.getComponentes().get(0);
        Todo placaMae = (Todo) gabinete.getComponentes().get(0);
        placaMae.adicionar(new Peca(2490.00, "Processador Intel Core i7-14700K"));
    }

    public void adicionaMemoria() {
        Todo gabinete = (Todo) computador.getComponentes().get(0);
        Todo placaMae = (Todo) gabinete.getComponentes().get(0);
        placaMae.adicionar(new Peca(890.00, "Memória RAM 32GB DDR5"));
    }

    public void adicionaArmazenamento() {
        Todo gabinete = (Todo) computador.getComponentes().get(0);
        Todo placaMae = (Todo) gabinete.getComponentes().get(0);
        placaMae.adicionar(new Peca(950.00, "SSD NVMe 2TB"));
        placaMae.adicionar(new Peca(4290.00, "Placa de Vídeo GeForce RTX 4070 Super"));
    }

    public void adicionaOutros() {
        Todo gabinete = (Todo) computador.getComponentes().get(0);
        gabinete.adicionar(new Peca(720.00, "Fonte Modular 850W"));
        gabinete.adicionar(new Peca(460.00, "Water Cooler 240mm"));
        computador.adicionar(new Peca(1750.00, "Monitor Gamer 27 165Hz"));
        computador.adicionar(new Peca(380.00, "Teclado Mecânico RGB"));
        computador.adicionar(new Peca(290.00, "Mouse Gamer 26000 DPI"));
    }
}
