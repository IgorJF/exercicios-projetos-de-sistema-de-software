
package br.ufes.prova20242;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProdutoRepository {
    private static ProdutoRepository instancia = null;
    private List<Produto> produtos;
    
    private ProdutoRepository(){
        produtos = new ArrayList<>();
    }
    
    public static ProdutoRepository getInstancia(){
        if(instancia == null){
            instancia = new ProdutoRepository();
        }
        return instancia;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }
    
    public List<Produto> getProdutosPorCategoria(String categoria) {
        List<Produto> produtosFiltrados = new ArrayList<>();
        for (Produto produto : produtos) {
            if (produto.getCategoria().equalsIgnoreCase(categoria)) {
                produtosFiltrados.add(produto);
            }
        }
        return produtosFiltrados;
    }
    
    public Optional<Produto> procurarPorNome(String nomeProduto) {
        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nomeProduto)) {
                return Optional.of(produto);
            }
        }
        return Optional.empty();
    }   
}
