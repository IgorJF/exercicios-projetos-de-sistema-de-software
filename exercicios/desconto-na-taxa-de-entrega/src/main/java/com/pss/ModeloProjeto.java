package com.pss;

/**
 *
 * @author ana-luiza
 */
import java.time.LocalDateTime;

public class ModeloProjeto {

    public static void main(String[] args) {
        Cliente cliente = new Cliente("Ana Luiza", "Bronze", 10.0, "Rua A", "Guararema", "Alegre");
        
        Pedido pedido = new Pedido(LocalDateTime.now(), cliente);
        pedido.adicionarItem(new Item("Comida", 1, 50.0, "Alimentação"));
        pedido.adicionarItem(new Item("Livro", 1, 30.0, "Educação"));

        CalculadoraDeDescontoService service = new CalculadoraDeDescontoService();
        service.calcularDesconto(pedido);
        
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Subtotal: R$ " + pedido.getValorPedido());
        System.out.println("\nCupons aplicados:");

        for (CupomDescontoEntrega c : pedido.getCuponsDescontoEntrega()) {
            System.out.println("- " + c.getNomeMetodo() + " = R$ " + c.getValorDesconto());
        }

        System.out.println("\nDesconto total: R$ " + pedido.getDescontoConcedido());
    }
}
