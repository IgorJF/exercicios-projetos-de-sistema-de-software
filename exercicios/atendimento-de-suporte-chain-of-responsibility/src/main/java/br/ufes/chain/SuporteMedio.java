
package br.ufes.chain;

public class SuporteMedio extends Suporte{
    @Override
    public void tratarSolicitacao(Solicitacao solicitacao) {
        if(solicitacao == null){
            throw new IllegalArgumentException("Solicitacao nao pode ser nula");
        }
        if(solicitacao.getTipo().equals("RECLAMACAO_PRODUTO")){
            System.out.println("Tratando reclamacao de produto no suporte medio");
        }
        else if (proximoSuporte != null){
            proximoSuporte.tratarSolicitacao(solicitacao);
        }
    } 
}
