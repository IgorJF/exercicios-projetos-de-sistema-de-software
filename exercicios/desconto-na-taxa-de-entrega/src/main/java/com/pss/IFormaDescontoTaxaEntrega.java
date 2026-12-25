package com.pss;

/**
 *
 * @author ana-luiza
 */
public interface IFormaDescontoTaxaEntrega {
    CupomDescontoEntrega calcularDesconto(Pedido pedido);
    boolean seAplica(Pedido pedido); //verifica se os pedidos atendem as regras dessa classe de desconto
}
