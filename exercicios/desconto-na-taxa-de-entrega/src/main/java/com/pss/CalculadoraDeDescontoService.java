package com.pss;

/**
 *
 * @author ana-luiza
 */
import java.util.ArrayList;
import java.util.List;

public class CalculadoraDeDescontoService {
    private List<IFormaDescontoTaxaEntrega> metodos;
    
    public CalculadoraDeDescontoService(){
        this.metodos = new ArrayList<>();
        this.metodos.add(new FormaDescontoTaxaPorBairro());
        this.metodos.add(new FormaDescontoTaxaPorTipoCliente());
        this.metodos.add(new FormaDescontoTipoItem());
        this.metodos.add(new FormaDescontoValorPedido(200.00));
    }
    
    public void calcularDesconto(Pedido pedido){
        if(pedido == null){
            throw new IllegalArgumentException("O pedido nã");
        }
        double limite = 10.00;
        
        for(IFormaDescontoTaxaEntrega m : metodos){
            double saldoRestante = limite - pedido.getDescontoConcedido();
            
            if(saldoRestante <= 0){
                break;
            }
            
            if(m.seAplica(pedido)){
                CupomDescontoEntrega cupom = m.calcularDesconto(pedido);
                
                if(cupom.getValorDesconto() > 0){
                    double valor = cupom.getValorDesconto();
                    String nome = cupom.getNomeMetodo();
                    
                    if(valor > saldoRestante){
                        valor = saldoRestante;
                        nome = nome + "(Parcial)";
                    }
                    
                    //cupom é passado para o pedido guardar
                    pedido.aplicarDesconto(new CupomDescontoEntrega(nome, valor));
                }
            }
        }
    }
}
