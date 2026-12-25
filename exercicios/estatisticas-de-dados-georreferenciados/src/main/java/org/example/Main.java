package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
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

        AvaliadorEstatisticoDeDadosRegistradosService avaliadorEstatistico = new AvaliadorEstatisticoDeDadosRegistradosService(new OperacaoMedia());

        double resultadoMedia = avaliadorEstatistico.calcular(dadosRegistrados);
        System.out.println("Media: " + resultadoMedia);

        avaliadorEstatistico.setOperacaoEstatistica(new OperacaoMaximo());
        double resultadoMaximo = avaliadorEstatistico.calcular(dadosRegistrados);
        System.out.println("Maximo: " + resultadoMaximo);
    }
}