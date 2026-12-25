package br.ufes.prova20252;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public final class UsuarioRepository implements IUsuarioRepository {

    private final List<Usuario> usuarios = new ArrayList<>();

    public UsuarioRepository() {
        usuarios.add(novoUsuario("fulano", "1234", "",
                Arrays.asList(new Permissao("remover outros usuários"),
                        new Permissao("imprimir relatório vendas"),
                        new Permissao("alterar senha"))));
        usuarios.add(novoUsuario("beltrano", "4321", "S@1T!",
                Arrays.asList(new Permissao("visualizar dados de boleto"))));
    }

    private Usuario novoUsuario(String nome, String senhaPlana, String salt,
            List<Permissao> permissoes) {
        String hash = gerarHash(senhaPlana + salt);
        return new Usuario(nome, hash, salt, permissoes);
    }

    private String gerarHash(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(texto.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte byte_ : bytes) {
                sb.append(String.format("%02x", byte_));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 indisponível.", e);
        }
    }
    
    @Override
    public Optional<Usuario> buscarPorNome(String nome) {
        if (nome == null) {
            return Optional.empty();
        }
        for (Usuario usuario : usuarios) {
            if (usuario.getNome().equalsIgnoreCase(nome)) {
                return Optional.of(usuario);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<UsuarioDTO> buscarTodos() {
        List<UsuarioDTO> dtos = new ArrayList<>();
        for (Usuario usuario : usuarios) {
            dtos.add(UsuarioDTO.of(usuario));
        }
        return dtos;
    }
}
