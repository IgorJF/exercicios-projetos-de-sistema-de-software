
package br.ufes.prova20252;

/**
 *
 * @author igorj
 */
public class Prova20252 {

    public static void main(String[] args) {
        IUsuarioRepository usuarioRepository = new UsuarioRepository();
        HashStrategy hashComSalt = new HashComSalt();
        try {
            AutenticacaoService autenticador = new AutenticacaoService(usuarioRepository);
            System.out.println("--- Autenticação ---");
            boolean autenticado = autenticador.autenticar("fulano", "1234", hashComSalt);
            System.out.println("Fulano autenticado? " + autenticado);
            SimulaLatenciaService.gerarLatenciaAleatoria();
            if (autenticado) {
                System.out.println("Fulano pode alterar senha? "
                + autenticador.possuiAcesso("alterar senha", "fulano"));
            }
            try {
                autenticador.possuiAcesso("alterar senha", "fulano");
            } catch (RuntimeException ex) {
                System.out.println("Exceção esperada após expiração: " + ex.getMessage());
            }
            SessaoUsuarioAutenticado.getInstance().encerrarSessao();
        } catch (Exception ex) {
            System.out.println("Falha: " + ex.getMessage());
        }
    }
}
