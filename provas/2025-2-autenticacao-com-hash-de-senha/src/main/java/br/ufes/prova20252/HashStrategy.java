
package br.ufes.prova20252;

public interface HashStrategy {
    String gerarHash(String texto);
    boolean autenticar(String senhaDigitada, Usuario usuarioRegistrado);
}
