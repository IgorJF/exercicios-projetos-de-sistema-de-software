package br.ufes.autorizacao.modulo.transacao;

import br.ufes.autorizacao.model.Transacao;
import java.util.ArrayList;
import java.util.List;

public class AutorizacaoTransacaoService {

    private List<RegraAutorizacaoTratador> tratadores = new ArrayList<>();

    public AutorizacaoTransacaoService() {
        tratadores.add(new RegraSaldoTratador());
        tratadores.add(new RegraValorMaximoTratador());
        tratadores.add(new RegraBloqueioJudicialTratador());
    }

    public void processar(List<Transacao> transacoes) {
        for (Transacao transacao : transacoes) {
            for (RegraAutorizacaoTratador tratador : tratadores) {
                if (tratador.seAplica(transacao)) {
                    tratador.processar(transacao);
                    if (!transacao.isAprovada()) {
                        break;
                    }
                }
            }
        }
    }
}
