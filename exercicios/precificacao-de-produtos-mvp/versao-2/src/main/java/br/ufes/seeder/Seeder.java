package br.ufes.seeder;

import br.ufes.model.Categoria;
import br.ufes.model.HistoricoPreco;
import br.ufes.model.Produto;
import br.ufes.repository.ICategoriaRepository;
import br.ufes.repository.IHistoricoPrecoRepository;
import br.ufes.repository.IProdutoRepository;
import br.ufes.service.CalculoPrecoService;
import java.time.LocalDate;

public class Seeder {
    public Seeder(ICategoriaRepository categorias, IProdutoRepository produtos, IHistoricoPrecoRepository historicos){
        criarCategoriasIniciais(categorias);
        criarProdutosIniciais(produtos, categorias, historicos);
    }

    private void criarCategoriasIniciais(ICategoriaRepository categorias) {
        categorias.salvar(new Categoria("Educação", 25.0));
        categorias.salvar(new Categoria("Papelaria", 30.0));
        categorias.salvar(new Categoria("Alimentação", 22.0));
        categorias.salvar(new Categoria("Lazer", 35.0));
        categorias.salvar(new Categoria("Entretenimento", 40.0));
        categorias.salvar(new Categoria("Higiene", 28.0));
        categorias.salvar(new Categoria("Limpeza", 25.0));
    }

    private void criarProdutosIniciais(IProdutoRepository produtos, ICategoriaRepository categorias, IHistoricoPrecoRepository historicos){
        Categoria educacao = buscarCategoria(categorias, "Educação");
        Categoria papelaria = buscarCategoria(categorias, "Papelaria");
        Categoria alimentacao = buscarCategoria(categorias, "Alimentação");
        Categoria lazer = buscarCategoria(categorias, "Lazer");
        Categoria entretenimento = buscarCategoria(categorias, "Entretenimento");
        Categoria higiene = buscarCategoria(categorias, "Higiene");
        Categoria limpeza = buscarCategoria(categorias, "Limpeza");

        adicionarProduto(produtos, historicos, "Livro didático", 45.00, educacao);
        adicionarProduto(produtos, historicos, "Livro paradidático", 30.00, educacao);
        adicionarProduto(produtos, historicos, "Mochila escolar", 70.00, educacao);

        adicionarProduto(produtos, historicos, "Caderno universitário", 16.00, papelaria);
        adicionarProduto(produtos, historicos, "Lápis grafite HB", 1.20, papelaria);
        adicionarProduto(produtos, historicos, "Caneta esferográfica azul", 2.20, papelaria);
        adicionarProduto(produtos, historicos, "Borracha branca", 1.00, papelaria);
        adicionarProduto(produtos, historicos, "Apontador com depósito", 3.50, papelaria);

        adicionarProduto(produtos, historicos, "Jogo de tabuleiro", 55.00, lazer);
        adicionarProduto(produtos, historicos, "Bola recreativa", 40.00, lazer);
        adicionarProduto(produtos, historicos, "Quebra-cabeça 500 peças", 35.00, lazer);

        adicionarProduto(produtos, historicos, "Fone de ouvido", 48.00, entretenimento);
        adicionarProduto(produtos, historicos, "Caixa de som portátil", 80.00, entretenimento);
        adicionarProduto(produtos, historicos, "Revista de passatempos", 12.00, entretenimento);

        adicionarProduto(produtos, historicos, "Biscoito integral", 5.50, alimentacao);
        adicionarProduto(produtos, historicos, "Suco de uva 1 L", 9.00, alimentacao);
        adicionarProduto(produtos, historicos, "Barra de cereal", 3.20, alimentacao);

        adicionarProduto(produtos, historicos, "Sabonete", 2.80, higiene);
        adicionarProduto(produtos, historicos, "Creme dental", 5.50, higiene);

        adicionarProduto(produtos, historicos, "Detergente líquido", 2.60, limpeza);
        adicionarProduto(produtos, historicos, "Esponja multiuso", 1.70, limpeza);
    }

    private Categoria buscarCategoria(ICategoriaRepository categorias, String nome) {
        for (Categoria categoria : categorias.listar()){
            if (categoria.getNomeCategoria().equalsIgnoreCase(nome)){
                return categoria;
            }
        }
        return null;
    }

    private void adicionarProduto(IProdutoRepository produtos, IHistoricoPrecoRepository historicos, String nome, double precoCusto, Categoria categoria){
        if (categoria != null){
            Produto produto = new Produto(nome, precoCusto, categoria);
            produtos.salvar(produto);
            criarHistoricoInicial(produto, historicos);
        }
    }

    private void criarHistoricoInicial(Produto produto, IHistoricoPrecoRepository historicos){
        double percentualLucro = produto.getCategoria().getPercentualLucro();
        double precoVenda = CalculoPrecoService.calcularPrecoVenda(produto.getPrecoCusto(), percentualLucro);
        produto.setMargemLucro(percentualLucro);
        produto.setPrecoVenda(precoVenda);
        historicos.salvar(new HistoricoPreco(produto.getIdProduto(), LocalDate.now().minusDays(10), percentualLucro, precoVenda));
    }
}