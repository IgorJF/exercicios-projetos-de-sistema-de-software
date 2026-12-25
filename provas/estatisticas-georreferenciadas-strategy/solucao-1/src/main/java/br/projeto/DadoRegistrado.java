package br.projeto;

import java.time.LocalDateTime;
import java.util.Objects;

public final class DadoRegistrado {

    private final LocalDateTime dataHora;
    private final CoordenadaGeografica coordenadaGeografica;
    private final double valor;

    public DadoRegistrado(LocalDateTime dataHora, CoordenadaGeografica coordenadaGeografica, double valor) {
        this.dataHora = Objects.requireNonNull(dataHora, "A data e hora devem ser informadas.");
        this.coordenadaGeografica = Objects.requireNonNull(
                coordenadaGeografica,
                "A coordenada geografica deve ser informada."
        );
        this.valor = valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public CoordenadaGeografica getCoordenadaGeografica() {
        return coordenadaGeografica;
    }

    public double getValor() {
        return valor;
    }
}
