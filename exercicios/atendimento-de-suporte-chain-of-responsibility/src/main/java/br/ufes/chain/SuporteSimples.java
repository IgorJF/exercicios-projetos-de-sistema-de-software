package br.ufes.chain;

public class SuporteSimples extends Suporte{
    @Override
    public void tratarSolicitacao(Solicitacao solicitacao) {
        if(solicitacao == null){
            throw new IllegalArgumentException("Solicitacao nao pode ser nula");
        }
        if(solicitacao.getTipo().equals("DUVIDA_GERAL")){
            System.out.println("Tratando duvida geral no suporte simples");
        }
        else if (proximoSuporte != null){
            proximoSuporte.tratarSolicitacao(solicitacao);
        }
    }
}
