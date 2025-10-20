public class ComandaClassicPedidoBuilder implements PedidoBuilder {
    private ComandaCozinha comanda = new ComandaCozinha();

    @Override
    public void buildLanche() {
        comanda.adicionarInstrucao("Fritar pastel de frango por 3 minutos");
    }

    @Override
    public void buildBebida() {
        comanda.adicionarInstrucao("Servir 1 refrigerante gelado(lata)");
    }

    @Override
    public void buildAcompanhamento() {
        comanda.adicionarInstrucao("Fritar 1 porção média de batata");
    }

    @Override
    public void buildSobremesa() {
        comanda.adicionarInstrucao("Servir 1 bolo de pote");
    }

    @Override
    public void buildMolho() {
        comanda.adicionarInstrucao("Separar 2 saches de ketchup");
    }
    public Object getProdutoFinal(){
        return comanda;
    }
}
