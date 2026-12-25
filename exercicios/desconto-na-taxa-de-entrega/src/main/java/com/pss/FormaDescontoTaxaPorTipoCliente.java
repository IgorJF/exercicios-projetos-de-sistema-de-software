package com.pss;

/**
 *
 * @author ana-luiza
 */
import java.util.HashMap;
import java.util.Map;

public class FormaDescontoTaxaPorTipoCliente implements IFormaDescontoTaxaEntrega {
    private Map<String, Double> descontosPorTipoCliente;
    private String tipoCliente;
    
    public FormaDescontoTaxaPorTipoCliente() {
        this.descontosPorTipoCliente = new HashMap<>();
        this.descontosPorTipoCliente.put("Ouro", 3.00);
        this.descontosPorTipoCliente.put("Prata", 2.00);
        this.descontosPorTipoCliente.put("Bronze", 1.00);
    }
    
    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido) {
        if (pedido.getCliente() != null) {
            this.tipoCliente = pedido.getCliente().getTipo();
        }

        double valorDesconto = 0.0;

        if (this.tipoCliente != null && this.descontosPorTipoCliente.containsKey(this.tipoCliente)) {
            valorDesconto = this.descontosPorTipoCliente.get(this.tipoCliente);
        }

        return new CupomDescontoEntrega("Desconto Tipo Cliente: " + this.tipoCliente, valorDesconto);
    }

    @Override
    public boolean seAplica(Pedido pedido) {
    if (this.tipoCliente == null && pedido.getCliente() != null) {
        this.tipoCliente = pedido.getCliente().getTipo();
    }

        return this.tipoCliente != null && this.descontosPorTipoCliente.containsKey(this.tipoCliente);
    }
}
