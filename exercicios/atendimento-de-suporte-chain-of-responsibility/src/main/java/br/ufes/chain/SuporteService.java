package br.ufes.chain;

import java.util.ArrayList;
import java.util.List;

public class SuporteService {
    private List<Suporte> suportes = new ArrayList<>();
    
    public SuporteService(){
        suportes.add(new SuporteSimples());
        suportes.add(new SuporteMedio());
        suportes.add(new SuporteAvancado());
    }
    
    public void resolverSolicitacao(Solicitacao solicitacao){
        if(solicitacao == null){
            throw new IllegalArgumentException("Solicitacao nao pode ser nula");
        }
        for(Suporte suporte : suportes){
            suporte.tratarSolicitacao(solicitacao);
        }
    }
    
    public void resolverSolicitacoes(List<Solicitacao> solicitacoes){
        if(solicitacoes.size() < 1){
            throw new IllegalArgumentException("Solicitacoes nao pode ser vazia");
        }
        for(Solicitacao solicitacao : solicitacoes){
            for(Suporte suporte : suportes){
                try{
                    suporte.tratarSolicitacao(solicitacao);
                } catch(Exception e){}
            }
        }
    }
}
