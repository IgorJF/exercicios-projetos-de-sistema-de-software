
package br.ufes.templatemethodslide;

import java.util.Map;

public abstract class AutenticarTemplate {
    
    public final boolean autenticar(String nome, String codigo){
        return verificarCredenciais(coletarCredenciais(nome, codigo));
    }
    
    protected abstract Map<String, String> coletarCredenciais(String nome, String codigo);
    protected abstract boolean verificarCredenciais(Map<String, String> credenciais);
}
