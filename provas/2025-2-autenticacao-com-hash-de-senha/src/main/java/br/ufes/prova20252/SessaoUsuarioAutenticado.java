
package br.ufes.prova20252;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class SessaoUsuarioAutenticado {
    private Optional<Usuario> usuarioAutenticado = Optional.empty();
    private static SessaoUsuarioAutenticado instancia;

    private SessaoUsuarioAutenticado() {}
    
    public static SessaoUsuarioAutenticado getInstance(){
         if (instancia == null) {
            instancia = new SessaoUsuarioAutenticado();
        }
        return instancia;
    }
    
    public void iniciarSessao(Usuario usuario) {
        if (usuario != null) {
            this.usuarioAutenticado = Optional.of(usuario);
        }
    }

    public void encerrarSessao() {
        this.usuarioAutenticado = Optional.empty();
    }
    
    public boolean isSessaoAtiva() {
        return usuarioAutenticado.isPresent();
    }

    public Optional<Usuario> getUsuarioAutenticado() {
        return usuarioAutenticado;
    }
    
    public String formatarData(LocalDateTime dataHora){
        LocalDateTime agora = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String dataFormatada = agora.format(formatter);
        return dataFormatada;
    }
    
}
