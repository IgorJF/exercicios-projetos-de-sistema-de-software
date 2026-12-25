package com.pss;

/**
 *
 * @author ana-luiza
 */
public class FormaDescontoTaxaPorBairro implements IFormaDescontoTaxaEntrega {
    private String bairroCliente;
    
    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido){
        if(pedido.getCliente() != null){
            this.bairroCliente = pedido.getCliente().getBairro();
        }
        
        double valor = 0.0;
        if(bairroCliente != null){
            if(bairroCliente.equalsIgnoreCase("Centro")){
                valor = 2.00;
            } else if(bairroCliente.equalsIgnoreCase("Bela Vista")){
                valor = 3.00;
            } else if(bairroCliente.equalsIgnoreCase("Cidade Maravilhosa")){
                valor = 1.50;
            }
        }
        
        return new CupomDescontoEntrega("Desconto Bairro: " + bairroCliente, valor);
    }
    
    @Override
    public boolean seAplica(Pedido pedido){
        //se o calculo anterior identificou um bairro elegivel com desconto > 0
        if(bairroCliente == null){
            if(pedido.getCliente() != null){
                this.bairroCliente = pedido.getCliente().getBairro();
            }
        }
        return bairroCliente != null && (bairroCliente.equalsIgnoreCase("Centro") ||
                bairroCliente.equalsIgnoreCase("Bela Vista") ||
                bairroCliente.equalsIgnoreCase("Cidade Maravilhosa"));
    
    }
}
