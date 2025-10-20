public class ComandaPedidoVeganoBuilder implements PedidoBuilder {
    ComandaCozinha comanda = new ComandaCozinha();

    @Override
    public void buildLanche() {
        comanda.adicionarInstrucao("Montar um hamburguer vegano");
    }

    @Override
    public void buildBebida() {
        comanda.adicionarInstrucao("Servir um copo de suco de laranja");
    }

    @Override
    public void buildAcompanhamento() {
        comanda.adicionarInstrucao("Fritar uma porção de anéis de cebola");
    }

    @Override
    public void buildSobremesa() {
        comanda.adicionarInstrucao("Servir uma porção de salada de frutas");
    }

    @Override
    public void buildMolho() {
        comanda.adicionarInstrucao("Separar dois sachês de mostarda");
    }

    @Override
    public Object getProdutoFinal() {
        return comanda;
    }
}
