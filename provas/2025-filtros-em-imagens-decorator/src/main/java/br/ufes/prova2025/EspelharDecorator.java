
package br.ufes.prova2025;

import java.awt.image.BufferedImage;

public class EspelharDecorator extends EstilizacaoDecorator{

    public EspelharDecorator(ImagemComponente imagem) {
        super(imagem);
    }

    
    @Override
    public void aplicarEstilo(){
        BufferedImage imagemOriginal = getImagem();
        BufferedImage resultado = new BufferedImage(
                imagemOriginal.getWidth(), imagemOriginal.getHeight(),
                BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < imagemOriginal.getHeight(); y++) {
            for (int x = 0; x < imagemOriginal.getWidth(); x++) {
                resultado.setRGB(imagemOriginal.getWidth() - x - 1, y,
                        imagemOriginal.getRGB(x, y));
            }
        }

        imagemProcessada = resultado;
    }
}
