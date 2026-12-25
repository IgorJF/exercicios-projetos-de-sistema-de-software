
package br.ufes.prova20242;

public class CalcularImpostoService {
    private TipoCategoria primeiraCategoria;
    
    public CalcularImpostoService(){
        TipoCategoria essencial = new CategoriaEssencial();
        TipoCategoria eletronico = new CategoriaEletronico();
        TipoCategoria luxo = new CategoriaLuxo();
        
        primeiraCategoria = essencial;
        essencial.setCategoria(eletronico);
        eletronico.setCategoria(luxo);
    }
    
    public void calcularImposto(Produto produto){
        primeiraCategoria.calcularValorFinal(produto);
    }
}
