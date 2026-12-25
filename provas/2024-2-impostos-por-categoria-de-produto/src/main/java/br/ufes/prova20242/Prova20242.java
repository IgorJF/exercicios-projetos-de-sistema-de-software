package br.ufes.prova20242;

public class Prova20242 {
    public static void main(String[] args) {
         ProdutoRepository repository = ProdutoRepository.getInstancia();

        Produto arroz = new Produto("Arroz", "Essencial", 100.00);
        Produto notebook = new Produto("Notebook", "Eletronico", 4000.00);
        Produto relogio = new Produto("Relogio", "Luxo", 10000.00);
        Produto celular = new Produto("Celular", "Eletronico", 2500.00);

        repository.getProdutos().add(arroz);
        repository.getProdutos().add(notebook);
        repository.getProdutos().add(relogio);
        repository.getProdutos().add(celular);
        
        CalcularImpostoService calculadoraImpostoService = new CalcularImpostoService();
        
        for(Produto produto : repository.getProdutos()){
            calculadoraImpostoService.calcularImposto(produto);
        }
        
        for(Produto produto : repository.getProdutos()){
            System.out.println(produto.getImposto());
        }
    }
}
