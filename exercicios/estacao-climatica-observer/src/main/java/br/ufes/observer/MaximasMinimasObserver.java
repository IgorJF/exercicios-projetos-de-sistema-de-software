
package br.ufes.observer;

import java.util.ArrayList;
import java.util.List;

public class MaximasMinimasObserver implements Painel {
   private List<DadoClima> dadosClima;

   public MaximasMinimasObserver() {
       dadosClima = new ArrayList<>();
   }
   @Override
   public void atualizar(DadoClima dadoClima) {
       dadosClima.add(dadoClima);
       exibirMaximasMinimas();
   }
   private void exibirMaximasMinimas() {
       DadoClima climaMaximo = dadosClima.get(0);
       DadoClima climaMinimo = dadosClima.get(0);
       for (int i = 1; i < dadosClima.size(); i++) {
            DadoClima atual = dadosClima.get(i);
            if (atual.getTemperatura() > climaMaximo.getTemperatura()) {
                climaMaximo = atual; 
            }
            if (atual.getTemperatura() < climaMinimo.getTemperatura()) {
                climaMinimo = atual;
            }
        }
   }


}
