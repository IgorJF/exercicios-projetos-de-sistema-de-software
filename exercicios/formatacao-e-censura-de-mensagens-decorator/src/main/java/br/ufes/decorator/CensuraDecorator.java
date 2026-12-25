
package br.ufes.decorator;

public class CensuraDecorator extends MensagemDecorator{
    private static final String SIMBOLO = "*";
    private PalavrasRepository repositorio;

    public CensuraDecorator(Elemento elemento, PalavrasRepository repositorio) {
        super(elemento);
        this.repositorio = repositorio;
    }

    @Override
    public String imprimirTexto() {
        String texto = elemento.imprimirTexto();
        for (String palavra : repositorio.listar()) {
            int inicio = texto.toLowerCase().indexOf(palavra.toLowerCase()); //transforma o texto em minuscula e retorna a primeira posicao da palavra, se nao encontra retorna -1
            while (inicio != -1) {
                String censura = SIMBOLO.repeat(palavra.length()); //quantidade de caracteretes da palvra ja com os *
                texto = texto.substring(0, inicio) + censura + texto.substring(inicio + palavra.length()); //substreing substitui parte de uma palabra ou texto
                inicio = texto.toLowerCase().indexOf(palavra.toLowerCase()); //ai depois procura novamente uma palavra em toda string, mas como agora tem * no lugar de palabras, nao eh contado
            }
        }
        return texto;
    }
}
