
package br.ufes.prova2025;

import java.awt.Color;
import java.awt.image.BufferedImage;

public class BrilhoDecorator extends EstilizacaoDecorator {
    private int escala;
    
    public BrilhoDecorator(ImagemComponente imagem, int escala) {
        super(imagem);
        this.escala = escala;
    }

    @Override
    public BufferedImage aplicarEstilo(BufferedImage imagem) {
        BufferedImage resultado = new BufferedImage(
                imagem.getWidth(), imagem.getHeight(),
                BufferedImage.TYPE_INT_ARGB);

        int incremento = (int) (15.5 * escala);

        for (int y = 0; y < imagem.getHeight(); y++) {
            for (int x = 0; x < imagem.getWidth(); x++) {
                Color cor = new Color(imagem.getRGB(x, y), true);
                int vermelho = Math.max(0, Math.min(cor.getRed() + incremento, 255));
                int verde = Math.max(0, Math.min(cor.getGreen() + incremento, 255));
                int azul = Math.max(0, Math.min(cor.getBlue() + incremento, 255));

                resultado.setRGB(x, y,
                        new Color(vermelho, verde, azul, cor.getAlpha()).getRGB());
            }
        }

        return resultado;
    }

}