
package br.ufes.builderslide;

public class KitnetBuilder extends ImovelBuilder {

    @Override
    public void addImovel() {
        imovel = new Imovel("Kitnet", 40);
    }

    @Override
    public void addBanheiro() {
        imovel = new Ambiente("Banheiro", 2.2, imovel);
    }

    @Override
    public void addAmbiente() {}

}
