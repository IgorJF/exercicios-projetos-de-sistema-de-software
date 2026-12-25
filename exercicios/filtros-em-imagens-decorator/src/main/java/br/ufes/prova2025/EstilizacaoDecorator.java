
package br.ufes.prova2025;

import java.awt.image.BufferedImage;

public abstract class EstilizacaoDecorator extends ImagemComponente{
    protected ImagemComponente imagem;

    public EstilizacaoDecorator(ImagemComponente imagem) {
        this.imagem = imagem;
    }

    @Override
    public BufferedImage getImagem() {
        return imagem.getImagem();
    }
    
    public abstract BufferedImage aplicarEstilo(BufferedImage imagem);
}
