package com.pss;

/**
 *
 * @author ana-luiza
 */
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public class Pedido {
    private LocalDateTime data;
    private double taxaEntrega = 10.00;
    private double descontoConcedido = 0.0;
    private Cliente cliente;
    private List<Item> itens;
    private List<CupomDescontoEntrega> cupons;
    
    public Pedido(LocalDateTime data, Cliente cliente){
        if(data == null){
            throw new IllegalArgumentException("Data inválida. Informe nova data válida");
        }
        this.data = data;
        this.cliente = Objects.requireNonNull(cliente, "Informe um cliente válido");
        this.itens = new ArrayList<>();
        this.cupons = new ArrayList<>();
    }
    
    public void adicionarItem(Item item){
        if(item != null){
            this.itens.add(item);
        }
    }
    
    public double getValorPedido(){
        double total = 0.0;
        for(Item i : itens){
            total += i.getValorTotal();
        }
        return total;
    }
   
    public Cliente getCliente(){
        return cliente;
    }
    
    public List<Item> getItens(){
        return itens;
    }
    
    public double getTaxaEntrega(){
        return taxaEntrega;
    }
    //metodo que recebe o cupom da calculadora
    public void aplicarDesconto(CupomDescontoEntrega desconto){
        if(desconto != null){
            this.cupons.add(desconto);
            this.descontoConcedido += desconto.getValorDesconto();
        }
    }
    
    public double getDescontoConcedido(){
        return descontoConcedido;
    }
    
    public List<CupomDescontoEntrega> getCuponsDescontoEntrega(){
        return cupons;
    }
        
    @Override
    public String toString(){
        return "Cliente: " + cliente.getNome() + " - Data: " + data +" - Valor Pedido: " + getValorPedido();
    }
}
