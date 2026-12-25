
package br.ufes.prova20262;

import java.util.List;

public class OrdenacaoBolha implements IAlgoritmoStrategy {

    @Override
    public List<Integer> ordenar(List<Integer> numeros) {
        for (int i = 0; i < numeros.size() - 1; i++) {
            for (int j = 0; j < numeros.size() - 1 - i; j++) {
                if (numeros.get(j) > numeros.get(j + 1)) {
                    int auxiliar = numeros.get(j);

                    numeros.set(j, numeros.get(j + 1));
                    numeros.set(j + 1, auxiliar);
                }
            }
        }

        return numeros;
    }
}
