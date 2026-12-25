package br.projeto;

import br.projeto.estatistica.DesvioPadraoAmostralMedidaEstatisticaStrategy;
import br.projeto.estatistica.MaximoMedidaEstatisticaStrategy;
import br.projeto.estatistica.MediaMedidaEstatisticaStrategy;
import br.projeto.estatistica.MinimoMedidaEstatisticaStrategy;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public final class Principal2 {

    public static void main(String[] args) {
        List<DadoRegistrado> dadosRegistrados = new ArrayList<DadoRegistrado>();

        dadosRegistrados.add(new DadoRegistrado(
                LocalDateTime.of(2026, 5, 20, 8, 0),
                new CoordenadaGeografica(-20.7543, -41.5382),
                24.5));

        dadosRegistrados.add(new DadoRegistrado(
                LocalDateTime.of(2026, 5, 20, 8, 5),
                new CoordenadaGeografica(-20.7544, -41.5383),
                25.0));

        dadosRegistrados.add(new DadoRegistrado(
                LocalDateTime.of(2026, 5, 20, 8, 10),
                new CoordenadaGeografica(-20.7545, -41.5384),
                23.5));

        dadosRegistrados.add(new DadoRegistrado(
                LocalDateTime.of(2026, 5, 20, 8, 15),
                new CoordenadaGeografica(-20.7546, -41.5385),
                26.0));

        AvaliadorEstatisticoDeDadosRegistradosService avaliadorEstatistico =
                new AvaliadorEstatisticoDeDadosRegistradosService(new MediaMedidaEstatisticaStrategy());

        double media = avaliadorEstatistico.calcular(dadosRegistrados);
        System.out.println("Media: " + media);

        avaliadorEstatistico.setMedidaEstatisticaStrategy(new MinimoMedidaEstatisticaStrategy());
        double minimo = avaliadorEstatistico.calcular(dadosRegistrados);
        System.out.println("Minimo: " + minimo);

        avaliadorEstatistico.setMedidaEstatisticaStrategy(new MaximoMedidaEstatisticaStrategy());
        double maximo = avaliadorEstatistico.calcular(dadosRegistrados);
        System.out.println("Maximo: " + maximo);

        avaliadorEstatistico.setMedidaEstatisticaStrategy(new DesvioPadraoAmostralMedidaEstatisticaStrategy());
        double desvioPadraoAmostral = avaliadorEstatistico.calcular(dadosRegistrados);
        System.out.println("Desvio padrao amostral: " + desvioPadraoAmostral);
    }
}
