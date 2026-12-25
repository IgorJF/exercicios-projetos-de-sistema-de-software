package br.ufes.projetomvp;

import br.ufes.presenter.TelaPrincipalPresenter;
import br.ufes.repository.CategoriaRepository;
import br.ufes.repository.HistoricoPrecoRepository;
import br.ufes.repository.ICategoriaRepository;
import br.ufes.repository.IHistoricoPrecoRepository;
import br.ufes.repository.IProdutoRepository;
import br.ufes.repository.ProdutoRepository;
import br.ufes.seeder.Seeder;
import br.ufes.view.TelaPrincipal;

public class Projeto2 {
    public static void main(String[] args) {
        TelaPrincipal telaPrincipal = new TelaPrincipal();  
        ICategoriaRepository categoriaRepository = new CategoriaRepository();
        IProdutoRepository produtoRepository = new ProdutoRepository();
        IHistoricoPrecoRepository historicoRepository = new HistoricoPrecoRepository();
        Seeder seeder = new Seeder(categoriaRepository, produtoRepository, historicoRepository);
        TelaPrincipalPresenter telaPrincipalPresenter = new TelaPrincipalPresenter(telaPrincipal, categoriaRepository, produtoRepository, historicoRepository);
    }
}
