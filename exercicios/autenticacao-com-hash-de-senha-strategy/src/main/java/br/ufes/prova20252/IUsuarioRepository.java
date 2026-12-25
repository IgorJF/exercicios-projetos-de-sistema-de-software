
package br.ufes.prova20252;

import java.util.List;
import java.util.Optional;

public interface IUsuarioRepository {
    Optional<Usuario> buscarPorNome(String nomeUsuario);
    List<UsuarioDTO> buscarTodos();
}

