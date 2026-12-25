package br.ufes.decorator;

public class NegritoDecorator extends MensagemDecorator{
    private static final String SIMBOLO = "*";
    private String trecho;

    public NegritoDecorator(Elemento elemento, String trecho){
        super(elemento);
        if (trecho == null || trecho.isEmpty()){
            throw new IllegalArgumentException("O trecho nao pode ser nulo ou vazio");
        }
        this.trecho = trecho;
    }

    @Override
    public String imprimirTexto(){
        return elemento.imprimirTexto().replace(trecho, SIMBOLO + trecho + SIMBOLO);
    }
}
