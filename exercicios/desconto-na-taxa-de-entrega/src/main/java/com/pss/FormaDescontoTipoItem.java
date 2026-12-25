package com.pss;

/**
 *
 * @author ana-luiza
 */
import java.util.HashMap;
import java.util.Map;

public class FormaDescontoTipoItem implements IFormaDescontoTaxaEntrega{
    private Map<String,Double> descontosPorTipoItem;
    
    public FormaDescontoTipoItem() {
        this.descontosPorTipoItem = new HashMap<>();
        this.descontosPorTipoItem.put("Alimentação", 5.00);
        this.descontosPorTipoItem.put("Educação", 2.00);
        this.descontosPorTipoItem.put("Lazer", 1.50);
    }
    
    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido) {
        double valorTotalDesconto = 0.0;

        if (pedido.getItens() != null) {
            for (Item item : pedido.getItens()) {
                String tipo = item.getTipo();
                if (tipo != null && descontosPorTipoItem.containsKey(tipo)) {
                    valorTotalDesconto += descontosPorTipoItem.get(tipo);
                }
            }
        }
        if(valorTotalDesconto > 10.00){
            valorTotalDesconto = 10.00;
        }
        return new CupomDescontoEntrega("Desconto por Tipo de Item", valorTotalDesconto);
    }
    
    @Override
    public boolean seAplica(Pedido pedido) {
        if (pedido.getItens() == null) {
            return false;
        }

        for (Item item : pedido.getItens()) {
            if (item.getTipo() != null && descontosPorTipoItem.containsKey(item.getTipo())) {
                return true;
            }   
        }
        return false;
    }
    
}

