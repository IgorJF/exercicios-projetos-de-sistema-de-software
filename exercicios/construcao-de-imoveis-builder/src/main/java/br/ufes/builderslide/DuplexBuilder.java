
package br.ufes.builderslide;

public class DuplexBuilder extends ImovelBuilder {

    @Override
    public void addImovel() {
        imovel = new Imovel("Duplex", 20);
    }

    @Override
    public void addAmbiente() {
        imovel = new Ambiente("Piscina", 30, imovel);
        imovel = new Ambiente("Suite master 1", 50, imovel);
        imovel = new Ambiente("Suite master 2", 50, imovel);
    }

    @Override
    public void addBanheiro() {
        imovel = new Ambiente("Banheiro social 1o. andar", 8, imovel);
        imovel = new Ambiente("Banheiro social 2o. andar", 8.4, imovel);
        imovel = new Ambiente("Banheiro piscina", 4.2, imovel);
    }
}
