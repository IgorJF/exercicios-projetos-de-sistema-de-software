
package br.ufes.templatemethodslide;

/**
 *
 * @author igorj
 */
public class TemplateMethodSlide {

    public static void main(String[] args) {
        AutenticarTemplate autenticacaoToken = new AutenticacaoToken();
        AutenticarTemplate autenticacaoSenha = new AutenticacaoSenha();
        AutenticarTemplate autenticacaoBiometria = new AutenticacaoBiometria();
        
        String nome1 = "Ana";
        String nome2 = "Luiza";

        String codigoToken1 = "T43549NJNA1B2C3432434GEHH";
        String codigoToken2 = "T43549NA1B2";

        testarAutenticacao(autenticacaoToken, nome1, codigoToken1);
        testarAutenticacao(autenticacaoToken, nome2, codigoToken1);
        testarAutenticacao(autenticacaoToken, nome1, codigoToken2);

        String senha1 = "hugrtu2358";
        String senha2 = "435y";

        testarAutenticacao(autenticacaoSenha, nome1, senha1);
        testarAutenticacao(autenticacaoSenha, nome2, senha2);

        String codigoBiometria1 = "TTRETU";
        String codigoBiometria2 = "FFWRYJ";

        testarAutenticacao(autenticacaoBiometria, nome1, codigoBiometria1);
        testarAutenticacao(autenticacaoBiometria, nome2, codigoBiometria2);
    }
    
    private static void testarAutenticacao(AutenticarTemplate metodo, String nome, String codigo) {
        try {
            boolean autenticado = metodo.autenticar(nome, codigo);
            String codigoExibido = (metodo instanceof AutenticacaoBiometria bio) 
                    ? bio.getUltimoCodigoGerado() 
                    : codigo;
            
            if (autenticado) {
                System.out.println("Autenticado corretamente - " + codigoExibido);
            } else {
                System.out.println("Nao autenticado - " + codigoExibido);
            }
        } catch (RuntimeException rt) {
            System.out.println("Falha: " + rt.getMessage());
        } catch (Exception e) {
            System.out.println("Falha: " + e.getMessage());
        }
        System.out.println("---------------------------------");
    }
}
