
package br.ufes.builderslide;

/**
 *
 * @author igorj
 */
public class BuilderSlide {

    public static void main(String[] args) {
        try {
                Diretor diretor = new Diretor();
                
                Componente kitnet = diretor.build(new KitnetBuilder());
                kitnet = new Ambiente("Varanda frente", 10, kitnet);
                System.out.println(kitnet);

                Componente duplex = diretor.build(new DuplexBuilder());
                System.out.println(duplex);

            } catch (Exception ex) {
                System.out.println("Falha:\n" + ex.getMessage());
            }

    }
}
