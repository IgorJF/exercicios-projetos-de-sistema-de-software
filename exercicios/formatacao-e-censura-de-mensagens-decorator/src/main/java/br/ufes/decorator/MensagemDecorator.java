package br.ufes.decorator;

public abstract class MensagemDecorator extends Elemento {
    protected Elemento elemento;

    public MensagemDecorator(Elemento elemento){
        if (elemento == null){
            throw new IllegalArgumentException("O elemento nao pode ser nulo");
        }
        this.elemento = elemento;
    }

    @Override
    public String imprimirTexto(){
        return elemento.imprimirTexto();
    }
}