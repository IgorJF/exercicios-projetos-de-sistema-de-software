
package br.ufes.builderslide;

public abstract class ImovelBuilder {
    protected Componente imovel;

    public abstract void addImovel();

    public abstract void addAmbiente();

    public abstract void addBanheiro();

    public final Componente getImovel() {
        return imovel;
    }
}
