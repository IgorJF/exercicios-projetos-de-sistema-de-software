package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class VerficadorValidadeDados {
    public List<DadoRegistrado> verificarDados(List<DadoRegistrado> dadosRegistrados){
        if (dadosRegistrados.isEmpty()) {
            throw new IllegalArgumentException("A lista de dados registrados deve possuir pelo menos um elemento.");
        }

        List<DadoRegistrado> dadosRegistradosValidados = new ArrayList<DadoRegistrado>();

        for (DadoRegistrado dadoRegistrado : dadosRegistrados) {
            Objects.requireNonNull(dadoRegistrado, "A lista de dados registrados nao pode conter elementos nulos.");
            dadosRegistradosValidados.add(dadoRegistrado);
        }
        return dadosRegistradosValidados;
    }
}
