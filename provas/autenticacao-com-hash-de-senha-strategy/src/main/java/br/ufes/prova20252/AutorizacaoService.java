package br.ufes.prova20252;

import java.util.Optional;

public class AutorizacaoService {
    private final IUsuarioRepository repositorio;

    public AutorizacaoService(IUsuarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    public boolean possuiAcesso(String recurso) {
        if (recurso == null || recurso.trim().isEmpty()) {
            throw new IllegalArgumentException("Recurso inválido.");
        }
        SessaoUsuarioAutenticado contexto = SessaoUsuarioAutenticado.getInstance();
        if (!contexto.isSessaoAtiva()) {
            throw new IllegalStateException("Usuário não autenticado.");
        }
        Optional<Usuario> usuarioSessaoOpt = contexto.getUsuarioAutenticado();
        if (!usuarioSessaoOpt.isPresent()) {
            throw new IllegalStateException("Sessão inválida.");
        }
        Usuario usuarioSessao = usuarioSessaoOpt.get();
        Optional<Usuario> usuarioRepoOpt
                = repositorio.buscarPorNome(usuarioSessao.getNome());
        if (usuarioRepoOpt.isPresent()) {
            Usuario usuarioRepo = usuarioRepoOpt.get();
            return usuarioRepo.possuiPermissao(recurso);
        }
        return false;
    }
}
