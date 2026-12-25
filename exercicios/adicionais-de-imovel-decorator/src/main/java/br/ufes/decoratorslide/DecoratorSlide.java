
package br.ufes.decoratorslide;

/**
 *
 * @author igorj
 */
public class DecoratorSlide {

    public static void main(String[] args) {
        Elemento imovel1 = new Imovel("Duplex");
        Elemento imovel2 = new Imovel("CasaCampo");
        
        imovel1 = new PiscinaDecorator(imovel1, 20, 40000, "Piscina");
        imovel1 = new ChurrascariaDecorator(imovel1, 5, 10000, "Area de Churrasco");
        
        imovel2 = new PiscinaDecorator(imovel2, 15, 30000, "Piscina");
        imovel2 = new ChurrascariaDecorator(imovel2, 5, 10000, "Area de Churrasco");
        imovel2 = new JardimDecorator(imovel2, 10, 3000, "Jardim");
        
        System.out.println("Imovel 1: " + imovel1.calcularPreco() + " Area: " + imovel1.calcularArea());
        System.out.println("Imovel 2: " + imovel2.calcularPreco() + " Area: " + imovel2.calcularArea());
    }
}
