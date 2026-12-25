
package br.ufes.builderslide;

public class Diretor {
    public Componente build(ImovelBuilder builder) {
        builder.addImovel();
        builder.addBanheiro();
        builder.addAmbiente();
        return builder.getImovel();
    }

}
