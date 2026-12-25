package br.ufes.chain;

import java.util.ArrayList;
import java.util.List;

public class Chain {
    public static void main(String[] args) {
        Solicitacao solicitacao1 = new Solicitacao("DUVIDA_GERAL", "duvida");
        Solicitacao solicitacao2 = new Solicitacao("RECLAMACAO_PRODUTO", "reclamacao");
        Solicitacao solicitacao3 = new Solicitacao("DEVOLUCAO_PRODUTO", "devolucao");
        
        List<Solicitacao> solicitacoes = new ArrayList<>();
        solicitacoes.add(solicitacao1);
        solicitacoes.add(solicitacao2);
        solicitacoes.add(solicitacao3);
        
        try{
        //FORMA 1
        Suporte suporte1 = new SuporteSimples();
        Suporte suporte2 = new SuporteMedio();
        Suporte suporte3 = new SuporteAvancado();
        suporte1.setProximo(suporte2);
        suporte2.setProximo(suporte3);
        
        suporte1.tratarSolicitacao(solicitacao2);
        
        //FORMA 2
        SuporteService suporteService = new SuporteService();
        suporteService.resolverSolicitacao(solicitacao3);
        suporteService.resolverSolicitacoes(solicitacoes);
        } catch(IllegalArgumentException ill){
            System.out.println("Falha: " + ill.getMessage());
        } catch(Exception ex){
            System.out.println("Falha: " + ex.getMessage());
        }
    }
}
