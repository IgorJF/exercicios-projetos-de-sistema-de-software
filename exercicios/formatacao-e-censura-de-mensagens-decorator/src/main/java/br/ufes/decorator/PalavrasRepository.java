package br.ufes.decorator;

import java.util.ArrayList;
import java.util.List;

public class PalavrasRepository {
    private List<String> palavras = new ArrayList<>();

    public PalavrasRepository(){
        adicionar("flamengo");
        adicionar("merda");
        adicionar("horrivel");
    }

    public void adicionar(String palavra){
        if (!existe(palavra)){
            palavras.add(palavra.toLowerCase());
        }
    }

    private boolean existe(String palavra){
        return palavras.contains(palavra.toLowerCase());
    }

    public List<String> listar(){
        return palavras;
    }
}