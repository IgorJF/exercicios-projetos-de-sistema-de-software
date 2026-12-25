
package br.ufes.composite;

/**
 *
 * @author igorj
 */
public class Composite {
    public static void main(String[] args) {
        AceleradorGrafico aceleradorGrafico = new AceleradorGrafico(400,60,120);
        Componente memoria = new Memoria(250, 60, 200);
        Componente hardDisk = new HardDisk(300,40,80);
        Componente placaMae = new PlacaMae(600, 50,500);
        Componente cpu = new CPU(1000, 150, 300);
        Componente placaVideo = new PlacaVideo(2000, 250,600, aceleradorGrafico);
       
        Computador computador = new Computador();
        computador.addComponente(memoria);
        computador.addComponente(hardDisk);
        computador.addComponente(placaMae);
        computador.addComponente(cpu);
        computador.addComponente(placaVideo);
        
        System.out.println("Total: R$" + computador.getPrecoCusto());
        System.out.println("Lucro minimo: R$" + computador.getPrecoLucroMinimo());
        System.out.println("Lucro maximo: R$" + computador.getPrecoLucroMaximo());
    }
}
