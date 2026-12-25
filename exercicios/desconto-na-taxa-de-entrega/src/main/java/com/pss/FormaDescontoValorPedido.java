/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pss;

/**
 *
 * @author ana-luiza
 */
public class FormaDescontoValorPedido implements IFormaDescontoTaxaEntrega{
    private double limiteValorPedido;
    private static final double VALOR_DESCONTO = 5.0;
    
    public FormaDescontoValorPedido(double limiteValorPedido) {
        if (limiteValorPedido < 0) {
            throw new IllegalArgumentException("Valor limite do pedido não pode ser negativo.");
        }
        this.limiteValorPedido = limiteValorPedido;
    }
    
    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido) {
        double valor = 0.0;
        if (pedido.getValorPedido() > this.limiteValorPedido) {
            valor = VALOR_DESCONTO;
        }
        return new CupomDescontoEntrega("Desconto Valor Pedido", valor);
    }
    
    @Override
    public boolean seAplica(Pedido pedido) {
        return pedido.getValorPedido() > this.limiteValorPedido;
    }
}
