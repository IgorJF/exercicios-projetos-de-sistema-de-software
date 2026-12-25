package br.ufes.decorator;

public class ItalicoDecorator extends MensagemDecorator {
    private static final String SIMBOLO = "_";
    private String trecho;

    public ItalicoDecorator(Elemento elemento, String trecho){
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