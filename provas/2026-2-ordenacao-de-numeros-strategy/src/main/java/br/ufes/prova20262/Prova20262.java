
package br.ufes.prova20262;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author igorj
 */
public class Prova20262 {

    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(2);
        numeros.add(9);
        numeros.add(3);
        numeros.add(5);

        OrdenadorDeNumeros ordenadorDeNumeros =
            new OrdenadorDeNumeros(new OrdenacaoBolha());

        List<Integer> ordenacaoBolha = ordenadorDeNumeros.ordenar(numeros);

        System.out.println("Ordenação por bolha: " + ordenacaoBolha);

        ordenadorDeNumeros.setAlgoritmo(new OrdenacaoInsercao());

        List<Integer> ordenacaoInsercao = ordenadorDeNumeros.ordenar(numeros);

        System.out.println("Ordenação por inserção: " + ordenacaoInsercao);

        System.out.println("Lista original: " + numeros);
    }
}
