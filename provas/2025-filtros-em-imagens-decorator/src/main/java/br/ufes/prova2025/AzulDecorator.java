
package br.ufes.prova2025;

import java.awt.image.BufferedImage;

public class AzulDecorator extends EstilizacaoDecorator {

    public AzulDecorator(ImagemComponente imagem) {
        super(imagem);
    }

    @Override
    public void aplicarEstilo() {
        BufferedImage imagemOriginal = getImagem();
        BufferedImage resultado = new BufferedImage(
                imagemOriginal.getWidth(), imagemOriginal.getHeight(),
                BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < imagemOriginal.getHeight(); y++) {
            for (int x = 0; x < imagemOriginal.getWidth(); x++) {
                resultado.setRGB(x, y, imagemOriginal.getRGB(x, y) & 0xff0000ff);
            }
        }

        imagemProcessada = resultado;
    }

}
