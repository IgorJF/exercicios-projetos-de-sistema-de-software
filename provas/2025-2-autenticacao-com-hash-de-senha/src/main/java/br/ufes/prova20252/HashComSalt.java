
package br.ufes.prova20252;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashComSalt implements HashStrategy{
    @Override
    public String gerarHash(String texto){
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(texto.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("SHA-256 indisponível.", ex);
        }
    }
    
    @Override
    public boolean autenticar(String senhaDigitada, Usuario usuarioRegistrado){
        String senhaComSalt = senhaDigitada + usuarioRegistrado.getSalt();
        String hashInformado = gerarHash(senhaComSalt);
        return hashInformado.equals(usuarioRegistrado.getHashSenha());
    }
} 

