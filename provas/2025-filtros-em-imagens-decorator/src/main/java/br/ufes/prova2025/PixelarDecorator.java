
package br.ufes.prova2025;

import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public class PixelarDecorator extends EstilizacaoDecorator{
    private int tamanhoPixel;
    
    public PixelarDecorator(ImagemComponente imagem, int tamanhoPixel) {
        super(imagem);
        this.tamanhoPixel = tamanhoPixel;
    }

    
    @Override
    public void aplicarEstilo(){
        if (tamanhoPixel <= 0) {
            throw new IllegalArgumentException("O tamanho do pixel deve ser maior que zero");
        }

        BufferedImage imagemOriginal = getImagem();
        Raster origem = imagemOriginal.getData();
        WritableRaster destino = origem.createCompatibleWritableRaster();

        for (int y = 0; y < origem.getHeight(); y += tamanhoPixel) {
            for (int x = 0; x < origem.getWidth(); x += tamanhoPixel) {
                double[] pixel = origem.getPixel(x, y, (double[]) null);
                int fimY = Math.min(y + tamanhoPixel, destino.getHeight());
                int fimX = Math.min(x + tamanhoPixel, destino.getWidth());

                for (int destinoY = y; destinoY < fimY; destinoY++) {
                    for (int destinoX = x; destinoX < fimX; destinoX++) {
                        destino.setPixel(destinoX, destinoY, pixel);
                    }
                }
            }
        }

        imagemProcessada = new BufferedImage(imagemOriginal.getColorModel(), destino,
                imagemOriginal.isAlphaPremultiplied(), null);
    }
}
