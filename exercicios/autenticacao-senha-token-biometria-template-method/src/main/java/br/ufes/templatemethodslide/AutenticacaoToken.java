
package br.ufes.templatemethodslide;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AutenticacaoToken extends AutenticarTemplate{
    private List nomes = new ArrayList<>(List.of("Ana", "Fabio", "Julio"));
    
    @Override
    protected Map<String, String> coletarCredenciais(String nome, String codigo) {
        Map<String, String> credenciais = new HashMap<>();
        for(Object nomeLista : nomes){
            if(nomeLista.equals(nome)){
                credenciais.put(nome, codigo);
            }
        }
        return credenciais;
    }

    @Override
    protected boolean verificarCredenciais(Map<String, String> credenciais) {
        if (credenciais == null || credenciais.isEmpty()) {
            throw new RuntimeException("Nao foi possivel validar credenciais");
        }
        String codigoPadrao = "A1B2C3";
        for (String valor : credenciais.values()) {
            if (valor != null && valor.contains(codigoPadrao)) {
                return true;
            }
        }
        return false;
    }

}
