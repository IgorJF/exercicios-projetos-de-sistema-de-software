
package br.ufes.prova20252;

import java.util.List;
import java.util.stream.Collectors;

public class UsuarioDTO {
    private String nome;
    private List<String> permissoes;

    private UsuarioDTO(String nome, List<String> permissoes) {
        this.nome = nome;
        this.permissoes = permissoes;
    }
    
    //nao ensinou isso foi IA - eh outro padrao de projeto
    public static UsuarioDTO of(Usuario usuario) {
        if (usuario == null) {
            return null;
        }


        List<String> permissoesComoString = usuario.getPermissoes().stream()
                .map(Permissao::getRecurso) 
                .collect(Collectors.toList());

        return new UsuarioDTO(
            usuario.getNome(), 
            permissoesComoString
        );
    }

    public String getNome() {
        return nome;
    }

    public List<String> getPermissoes() {
        return permissoes;
    }

    @Override
    public String toString() {
        return "UsuarioDTO{" + "nome=" + nome + ", permissoes=" + permissoes + '}';
    }
}
