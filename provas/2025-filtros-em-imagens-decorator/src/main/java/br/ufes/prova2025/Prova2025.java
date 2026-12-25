
package br.ufes.prova2025;

/**
 *
 * @author igorj
 */
public class Prova2025 {

      public static void main(String[] args) {
        /*
        ImagemService imagem = new ImagemService(new Imagem("lenna.jpg"));
        SalvarImagemService salvarImagem = new SalvarImagemService();

        imagem.aplicarBrilho(2)
                .aplicarAzul()
                .pixelar(5);

        salvarImagem.salvar(imagem.getImagem(), "lenna-azul-iluminada-pixelada.jpg");

        imagem.espelhar()
                .rotacionar(90);

        salvarImagem.salvar(imagem.getImagem(),
                "lenna-azul-iluminada-pixelada-espelhada-rotacionada.jpg");
        */
        
        ImagemComponente imagem = new Imagem("imagem.jpg");
        AzulDecorator azul = new AzulDecorator(imagem);
        azul.aplicarEstilo();
        RotacaoDecorator rotacionada = new RotacaoDecorator(azul, 60);
        rotacionada.aplicarEstilo();
        
        SalvarImagemService salvarImagem = new SalvarImagemService();
        salvarImagem.salvar(rotacionada.getImagem(), "imagem azul e rotacionada");
    }
}
