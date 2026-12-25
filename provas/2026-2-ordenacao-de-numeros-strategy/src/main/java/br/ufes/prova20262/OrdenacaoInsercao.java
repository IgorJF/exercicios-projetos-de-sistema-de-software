
package br.ufes.prova20262;

import java.util.List;

public class OrdenacaoInsercao implements IAlgoritmoStrategy {

    @Override
    public List<Integer> ordenar(List<Integer> numeros) {
        for (int i = 1; i < numeros.size(); i++) {
            int atual = numeros.get(i);
            int j = i - 1;

            while (j >= 0 && numeros.get(j) > atual) {
                numeros.set(j + 1, numeros.get(j));
                j--;
            }

            numeros.set(j + 1, atual);
        }

        return numeros;
    }
}