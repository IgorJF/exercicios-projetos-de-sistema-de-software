
package br.ufes.compositeslide;

/**
 *
 * @author igorj
 */
public class CompositeSlide {

    public static void main(String[] args) {
        Produto produto1 = new Produto("Acerola", 10);
        Produto produto2 = new Produto("Abacaxi", 5);
        Produto produto3 = new Produto("Morango", 7);
        Produto produto4 = new Produto("Laranja", 3);
        Produto produto5 = new Produto("Pao", 2);
        
        Caixa caixa1 = new Caixa();
        Caixa caixa2 = new Caixa();
        Caixa caixa3 = new Caixa();
        
        caixa2.adicionar(produto1);
        caixa2.adicionar(produto2);
        
        caixa3.adicionar(produto3);
        
        caixa1.adicionar(caixa2);
        caixa1.adicionar(produto4);
        caixa1.adicionar(produto5);
        
        System.out.println(caixa1);
        System.out.println(caixa1.calcularPreco());
        System.out.println(caixa2);
        System.out.println(caixa2.calcularPreco());
        System.out.println(caixa3);
        System.out.println(caixa3.calcularPreco());
    }
}
