
package br.ufes.prova2025;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.Objects;
import java.util.UUID;
import javax.imageio.ImageIO;

public class SalvarImagemService {

    public Path salvar(BufferedImage imagem, String nome) {
        Objects.requireNonNull(imagem, "A imagem não pode ser nula");

        Path destino = Path.of(
                normalizarNome(nome) + "-" + UUID.randomUUID() + ".jpg")
                .toAbsolutePath();

        BufferedImage imagemRgb = converterParaRgb(imagem);
        gravar(imagemRgb, destino);
        return destino;
    }

    private void gravar(BufferedImage imagem, Path destino) {
        try {
            if (!ImageIO.write(imagem, "jpg", destino.toFile())) {
                throw new IllegalStateException(
                        "Não há suporte para gravação no formato JPG");
            }
        } catch (IOException excecao) {
            throw new UncheckedIOException(
                    "Não foi possível salvar a imagem: " + destino, excecao);
        }
    }

    private BufferedImage converterParaRgb(BufferedImage imagem) {
        BufferedImage resultado = new BufferedImage(
                imagem.getWidth(), imagem.getHeight(), BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < imagem.getHeight(); y++) {
            for (int x = 0; x < imagem.getWidth(); x++) {
                resultado.setRGB(x, y, imagem.getRGB(x, y));
            }
        }

        return resultado;
    }

    private String normalizarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            return "imagem";
        }

        String nomeArquivo = Path.of(nome).getFileName().toString();

        if (nomeArquivo.toLowerCase().endsWith(".jpg")) {
            return nomeArquivo.substring(0, nomeArquivo.length() - 4);
        }

        return nomeArquivo;
    }
}