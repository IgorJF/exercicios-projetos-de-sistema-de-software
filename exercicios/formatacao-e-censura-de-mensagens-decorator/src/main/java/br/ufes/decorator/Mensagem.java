package br.ufes.decorator;

public class Mensagem extends Elemento {

    public Mensagem(String texto) {
        this.texto = texto;
    }

    @Override
    public String imprimirTexto() {
        return texto;
    }
}
