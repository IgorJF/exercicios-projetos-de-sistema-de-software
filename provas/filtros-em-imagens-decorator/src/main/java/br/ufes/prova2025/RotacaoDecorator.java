
package br.ufes.prova2025;

import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;

public class RotacaoDecorator extends EstilizacaoDecorator{
    private int anguloInformado;
    
    public RotacaoDecorator(ImagemComponente imagem, int anguloInformado) {
        super(imagem);
        this.anguloInformado = anguloInformado;
    }

    
    @Override
    public void aplicarEstilo(){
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

        imagemProcessada = new AffineTransformOp(
                rotacao, AffineTransformOp.TYPE_BILINEAR).filter(imagemOriginal, null);
    }

}
