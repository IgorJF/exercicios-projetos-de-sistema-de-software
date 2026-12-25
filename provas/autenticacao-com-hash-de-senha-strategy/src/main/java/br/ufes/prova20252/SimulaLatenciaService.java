
package br.ufes.prova20252;

import java.util.concurrent.ThreadLocalRandom;

public class SimulaLatenciaService {
    private static final int LIMITE_SUPERIOR_MS = 3000;
    
    private SimulaLatenciaService(){}
    
    //ia tambem - nao sei o que eh isso
    public static void gerarLatenciaAleatoria(){
         try {
            long latencia = ThreadLocalRandom.current().nextLong(LIMITE_SUPERIOR_MS + 1);
            Thread.sleep(latencia);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

