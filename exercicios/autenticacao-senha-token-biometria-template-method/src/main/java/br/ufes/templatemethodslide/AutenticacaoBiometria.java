
package br.ufes.templatemethodslide;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AutenticacaoBiometria extends AutenticarTemplate{ 
    private String ultimoCodigoGerado;
    @Override
    protected Map<String, String> coletarCredenciais(String nome, String codigo) {
        Map<String, String> credenciais = new HashMap<>();
        this.ultimoCodigoGerado = codigo + (int) (Math.random() * 100);
        credenciais.put(nome, this.ultimoCodigoGerado);
        return credenciais;
    }

    @Override
    protected boolean verificarCredenciais(Map<String, String> credenciais) {
        if (credenciais == null || credenciais.isEmpty()) {
            throw new RuntimeException("Nao foi possivel validar credenciais");
        }
        for(int i = 0; i < 10;i++){
            if(i % 2 != 0){
                for (String valor : credenciais.values()) {
                    if (valor.contains(String.valueOf(i))){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public String getUltimoCodigoGerado() {
        return ultimoCodigoGerado;
    }
}