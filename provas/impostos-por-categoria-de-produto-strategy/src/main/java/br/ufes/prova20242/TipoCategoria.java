package br.ufes.prova20242;

public abstract class TipoCategoria {
    private TipoCategoria proximaCategoria;
    
    public abstract Imposto calcular(Produto produto);
    public abstract String getNomeCategoria();
    
    public void setCategoria(TipoCategoria proximaCategoria){
        this.proximaCategoria = proximaCategoria;
    }
    
    public void calcularValorFinal(Produto produto){
        if(produto == null){
            throw new IllegalArgumentException("Produto nao pode ser nulo");
        }
        if(produto.getCategoria().equals(getNomeCategoria())){
            Imposto impostoCalculado = calcular(produto);
            produto.setImposto(impostoCalculado);
        }
        else{
            if(proximaCategoria != null){
                proximaCategoria.calcularValorFinal(produto);
            }
        }
    }
}
