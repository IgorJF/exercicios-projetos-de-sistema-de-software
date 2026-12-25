
package br.ufes.prova2025;

import java.awt.Color;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.util.Objects;

public class ImagemService {

    private BufferedImage imagem;

    public ImagemService(Imagem imagem) {
        Imagem imagemObrigatoria = Objects.requireNonNull(imagem, "A imagem não pode ser nula");
        this.imagem = Objects.requireNonNull(imagemObrigatoria.getImagem(), "A imagem carregada não pode ser nula");
    }

    public ImagemService aplicarAzul() {
        BufferedImage imagemOriginal = getImagem();
        BufferedImage resultado = new BufferedImage(
                imagemOriginal.getWidth(), imagemOriginal.getHeight(),
                BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < imagemOriginal.getHeight(); y++) {
            for (int x = 0; x < imagemOriginal.getWidth(); x++) {
                resultado.setRGB(x, y, imagemOriginal.getRGB(x, y) & 0xff0000ff);
            }
        }

        imagem = resultado;
        return this;
    }

    public ImagemService aplicarBrilho(int escala) {
        BufferedImage imagemOriginal = getImagem();
        BufferedImage resultado = new BufferedImage(
                imagemOriginal.getWidth(), imagemOriginal.getHeight(),
                BufferedImage.TYPE_INT_ARGB);

        int incremento = (int) (15.5 * escala);

        for (int y = 0; y < imagemOriginal.getHeight(); y++) {
            for (int x = 0; x < imagemOriginal.getWidth(); x++) {
                Color cor = new Color(imagemOriginal.getRGB(x, y), true);
                int vermelho = Math.max(0, Math.min(cor.getRed() + incremento, 255));
                int verde = Math.max(0, Math.min(cor.getGreen() + incremento, 255));
                int azul = Math.max(0, Math.min(cor.getBlue() + incremento, 255));

                resultado.setRGB(x, y,
                        new Color(vermelho, verde, azul, cor.getAlpha()).getRGB());
            }
        }

        imagem = resultado;
        return this;
    }

    public ImagemService espelhar() {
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

        imagem = resultado;
        return this;
    }

    public ImagemService pixelar(int tamanhoPixel) {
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

        imagem = new BufferedImage(imagemOriginal.getColorModel(), destino,
                imagemOriginal.isAlphaPremultiplied(), null);
        return this;
    }

    public ImagemService rotacionar(int anguloInformado) {
        BufferedImage imagemOriginal = getImagem();
        int angulo = Math.floorMod(anguloInformado, 360);
        int largura = imagemOriginal.getWidth();
        int altura = imagemOriginal.getHeight();

        AffineTransform rotacao = new AffineTransform();
        rotacao.rotate(Math.toRadians(angulo), largura / 2.0, altura / 2.0);

        double deslocamentoX;
        double deslocamentoY;

        if (angulo <= 90) {
            deslocamentoX = rotacao.transform(new Point2D.Double(0, altura), null).getX();
            deslocamentoY = rotacao.transform(new Point2D.Double(0, 0), null).getY();
        } else if (angulo <= 180) {
            deslocamentoX = rotacao.transform(new Point2D.Double(largura, altura), null).getX();
            deslocamentoY = rotacao.transform(new Point2D.Double(0, altura), null).getY();
        } else if (angulo <= 270) {
            deslocamentoX = rotacao.transform(new Point2D.Double(largura, 0), null).getX();
            deslocamentoY = rotacao.transform(new Point2D.Double(largura, altura), null).getY();
        } else {
            deslocamentoX = rotacao.transform(new Point2D.Double(0, 0), null).getX();
            deslocamentoY = rotacao.transform(new Point2D.Double(largura, 0), null).getY();
        }

        AffineTransform translacao = AffineTransform.getTranslateInstance(
                -deslocamentoX, -deslocamentoY);
        rotacao.preConcatenate(translacao);

        imagem = new AffineTransformOp(
                rotacao, AffineTransformOp.TYPE_BILINEAR).filter(imagemOriginal, null);

        return this;
    }

    public BufferedImage getImagem() {
        return Objects.requireNonNull(imagem, "A imagem processada não pode ser nula");
    }
}