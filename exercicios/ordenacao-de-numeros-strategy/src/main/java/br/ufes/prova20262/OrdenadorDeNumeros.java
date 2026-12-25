
package br.ufes.prova20262;

import java.util.ArrayList;
import java.util.List;

public final class OrdenadorDeNumeros {
    private IAlgoritmoStrategy algoritmo;

    public OrdenadorDeNumeros(IAlgoritmoStrategy algoritmo) {
        setAlgoritmo(algoritmo);
    }

    public void setAlgoritmo(IAlgoritmoStrategy algoritmo) {
        if (algoritmo == null) {
            throw new IllegalArgumentException("O algoritmo não pode ser nulo.");
        }

        this.algoritmo = algoritmo;
    }

    public List<Integer> ordenar(List<Integer> numeros) {
        if (numeros == null) {
            throw new IllegalArgumentException("A lista não pode ser nula.");
        }

        List<Integer> copia = validarNumeros(numeros);

        List<Integer> resultado = algoritmo.ordenar(copia);

        return resultado;
    }

    private List<Integer> validarNumeros(List<Integer> numeros) {
        List<Integer> copia = new ArrayList<>();

        for (Integer numero : numeros) {
            if (numero == null) {
                throw new IllegalArgumentException(
                    "A lista não pode conter números nulos."
                );
            }

            copia.add(numero);
        }

        return copia;
    }
}
