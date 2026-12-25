
package br.ufes.templatemethodslide;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AutenticacaoSenha extends AutenticarTemplate{
    @Override
    protected Map<String, String> coletarCredenciais(String nome, String codigo) {
        Map<String, String> credenciais = new HashMap<>();
        credenciais.put(nome, codigo);
        return credenciais;
    }

    @Override
    protected boolean verificarCredenciais(Map<String, String> credenciais) {
        if (credenciais == null || credenciais.isEmpty()) {
            throw new RuntimeException("Nao foi possivel validar credenciais");
        }
        for (String codigo : credenciais.values()) {
            if (codigo.length() >= 6) {
                return true;
            }
        }
        return false;
    }
}
