
package br.ufes.prova20252;

import java.util.List;

public class Usuario {
    private String nome;
    private String hashSenha;
    private String salt;
    private boolean autenticado;
    private List<Permissao> permissoes;

    public Usuario(String nome, String hashSenha, String salt, List<Permissao> permissoes) {
        this.nome = nome;
        this.hashSenha = hashSenha;
        this.salt = salt;
        this.permissoes = permissoes;
    }

    public String getNome() {
        return nome;
    }

    public String getHashSenha() {
        return hashSenha;
    }

    public String getSalt() {
        return salt;
    }

    public boolean isAutenticado() {
        return autenticado;
    }

    public void setAutenticado(boolean autenticado) {
        this.autenticado = autenticado;
    }
    
    public boolean possuiPermissao(String recurso){
        for(Permissao permissao : permissoes){
            return permissao.getRecurso().equals(recurso);
        }
        return false;
    }

    public List<Permissao> getPermissoes() {
        return permissoes;
    } 
}
