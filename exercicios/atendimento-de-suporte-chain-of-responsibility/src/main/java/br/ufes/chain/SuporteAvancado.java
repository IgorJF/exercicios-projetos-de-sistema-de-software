package br.ufes.chain;

public class SuporteAvancado extends Suporte{
    @Override
    public void tratarSolicitacao(Solicitacao solicitacao) {
        if(solicitacao == null){
            throw new IllegalArgumentException("Solicitacao nao pode ser nula");
        }
        if(solicitacao.getTipo().equals("DEVOLUCAO_PRODUTO")){
            System.out.println("Tratando devolucao de produto no suporte avancado");
        }
        else if (proximoSuporte != null){
            proximoSuporte.tratarSolicitacao(solicitacao);
        }
        else{
            throw new IllegalArgumentException("Solicitacao nao pode ser tratada por esse suporte");
        }
    }
}
