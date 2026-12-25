
package br.ufes.prova2025;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;
import javax.imageio.ImageIO;

public class Imagem extends ImagemComponente {

    private final BufferedImage imagem;

    public Imagem(String caminhoArquivo) {
        Objects.requireNonNull(caminhoArquivo, "O caminho da imagem não pode ser nulo");

        if (!caminhoArquivo.toLowerCase().endsWith(".jpg")) {
            throw new IllegalArgumentException("Informe um arquivo JPG");
        }

        imagem = carregar(caminhoArquivo);

        if (imagem == null) {
            throw new IllegalArgumentException(
                    "Não foi possível decodificar a imagem: " + caminhoArquivo);
        }
    }

    private BufferedImage carregar(String caminhoArquivo) {
        try {
            return ImageIO.read(new File(caminhoArquivo));
        } catch (IOException excecao) {
            throw new UncheckedIOException(
                    "Não foi possível carregar a imagem: " + caminhoArquivo, excecao);
        }
    }

    @Override
    public BufferedImage getImagem() {
        return imagem;
    }
}