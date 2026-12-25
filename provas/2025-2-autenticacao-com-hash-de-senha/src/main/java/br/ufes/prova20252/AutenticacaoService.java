package br.ufes.prova20252;

import java.util.Optional;

public final class AutenticacaoService {
    private final IUsuarioRepository repositorio;

    public AutenticacaoService(IUsuarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    public boolean autenticar(String nomeUsuario, String senhaDigitada, HashStrategy tipoAutenticacao) {
        if (nomeUsuario == null || senhaDigitada == null) {
            throw new IllegalArgumentException("Credenciais ausentes.");
        }
        if (tipoAutenticacao == null) {
            throw new IllegalArgumentException("Tipo de autenticação ausente.");
        }
        Optional<Usuario> optlUsuario = repositorio.buscarPorNome(nomeUsuario);
        if (optlUsuario.isEmpty()) {
            return false;
        }
        Usuario usuarioRegistrado = optlUsuario.get();
        boolean autenticado = tipoAutenticacao.autenticar(senhaDigitada, usuarioRegistrado);
        if (autenticado) {
            usuarioRegistrado.setAutenticado(true);
            SessaoUsuarioAutenticado.getInstance().iniciarSessao(usuarioRegistrado);
        }
        return autenticado;
    }
    
    public boolean possuiAcesso(String permissao, String nomeUsuario){
        Optional<Usuario> optlUsuario = repositorio.buscarPorNome(nomeUsuario);
        Usuario usuarioRegistrado = optlUsuario.get();
        if (optlUsuario.isEmpty()) {
            return false;
        }
        else{
            if(usuarioRegistrado.possuiPermissao(permissao)){
                return true;
            }
        }
        return false;
    }

    public void logout() {
        SessaoUsuarioAutenticado.getInstance().encerrarSessao();
    }
}
