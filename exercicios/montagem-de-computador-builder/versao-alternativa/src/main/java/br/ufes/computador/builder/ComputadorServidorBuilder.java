
package br.ufes.computador.builder;

import br.ufes.computador.model.Peca;
import br.ufes.computador.model.Todo;

public class ComputadorServidorBuilder extends ComputadorBuilder {
    public void criaComputador() {
        computador = new Todo(350.00, "PC Servidor Web");
    }

    public void adicionaGabinete() {
        this.gabinete = new Todo(1150.00, "Gabinete Rack 4U");
        computador.adicionar(gabinete);
    }

    public void adicionaPlacaMae() {
        this.placaMae = new Todo(2400.00, "Placa-mãe Servidor C621");
        this.gabinete.adicionar(placaMae);
    }

    public void adicionaProcessador() {
        this.placaMae.adicionar(new Peca(3600.00, "Processador Intel Xeon Silver 4310"));
    }

    public void adicionaMemoria() {
        this.placaMae.adicionar(new Peca(1980.00, "Memória RAM 64GB DDR4 ECC"));
    }

    public void adicionaArmazenamento() {
        this.placaMae.adicionar(new Peca(1420.00, "SSD Enterprise 1.92TB (Unidade 1)"));
        this.placaMae.adicionar(new Peca(1420.00, "SSD Enterprise 1.92TB (Unidade 2)"));
        this.placaMae.adicionar(new Peca(890.00, "Placa de Rede Dual Port 10GbE"));
    }

    public void adicionaOutros() {
        this.gabinete.adicionar(new Peca(1450.00, "Fonte Redundante 750W"));
        this.gabinete.adicionar(new Peca(320.00, "Cooler Servidor Alto Fluxo"));
        computador.adicionar(new Peca(460.00, "Monitor LED 19,5"));
        computador.adicionar(new Peca(70.00, "Teclado Compacto USB"));
        computador.adicionar(new Peca(40.00, "Mouse Óptico Básico USB"));
    }
}
