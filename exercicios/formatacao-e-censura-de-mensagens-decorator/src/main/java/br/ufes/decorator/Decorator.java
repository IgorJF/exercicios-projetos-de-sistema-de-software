
package br.ufes.decorator;

/**
 *
 * @author igorj
 */
public class Decorator {
    public static void main(String[] args) {
        try{
            Elemento mensagem = new Mensagem("Boa noite, Boa tarde, bom dia");
            System.out.println(mensagem.imprimirTexto());
            mensagem = new NegritoDecorator(mensagem, "Boa");
            System.out.println(mensagem.imprimirTexto());
            mensagem = new ItalicoDecorator(mensagem, "tarde");
            System.out.println(mensagem.imprimirTexto());
            
            PalavrasRepository repositorio = new PalavrasRepository();
            mensagem = new Mensagem("Flamengo eh uma merda horrivel");
            mensagem = new CensuraDecorator(mensagem, repositorio);
            System.out.println(mensagem.imprimirTexto());
        }catch (IllegalArgumentException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
