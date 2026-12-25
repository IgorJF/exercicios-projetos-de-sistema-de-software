package br.ufes.autorizacao.modulo.transacao;

import br.ufes.autorizacao.model.Transacao;
import java.util.HashMap;
import java.util.Map;

public class RegraValorMaximoTratador implements RegraAutorizacaoTratador {

    private Map<String, Double> valoresMaximosPorTipo = new HashMap<>();

    public RegraValorMaximoTratador() {
        valoresMaximosPorTipo.put("Comum", 1000.00);
        valoresMaximosPorTipo.put("Premium", 10000.00);
    }

    @Override
    public boolean seAplica(Transacao transacao) {
        return transacao != null
                && Double.isFinite(transacao.getValor())
                && valoresMaximosPorTipo.containsKey(transacao.getTipo());
    }

    @Override
    public void processar(Transacao transacao) {
        double valorMaximo = valoresMaximosPorTipo.getOrDefault(transacao.getTipo(), 0.00);
        boolean aprovada = transacao.getValor() <= valorMaximo;
        transacao.adicionarAutorizacao("Regra de Valor Máximo", aprovada);
    }
}
