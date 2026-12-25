package br.ufes.computador;

import br.ufes.computador.builder.ComputadorGamerBuilder;
import br.ufes.computador.builder.ComputadorPadraoBuilder;
import br.ufes.computador.builder.ComputadorServidorBuilder;
import br.ufes.computador.model.Peca;
import br.ufes.computador.model.Todo;
import br.ufes.computador.builder.Diretor;

/**
 * @author Clayton
 */
public class Principal {

   public static void main(String[] args) {

        Diretor diretor = new Diretor();

        Todo pcEscritorio = diretor.build(new ComputadorPadraoBuilder());
        System.out.println("Descricao: " + pcEscritorio.getDescricao());
        System.out.println("Preco total: " + String.format("%.2f", pcEscritorio.getPreco()));
        System.out.println();

        Todo pcGamer = diretor.build(new ComputadorGamerBuilder());
        pcGamer.adicionar(new Peca(1420.00, "SSD Enterprise 1.92TB (Unidade 1)"));
        System.out.println("Descricao: " + pcGamer.getDescricao());
        System.out.println("Preco total: " + String.format("%.2f", pcGamer.getPreco()));
        System.out.println();

        Todo pcServidorWeb = diretor.build(new ComputadorServidorBuilder());
        System.out.println("Descricao: " + pcServidorWeb.getDescricao());
        System.out.println("Preco total: " + String.format("%.2f", pcServidorWeb.getPreco()));
    }
}
