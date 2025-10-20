public class ComandaPedidoKidsBuilder implements PedidoBuilder {
    ComandaCozinha comanda = new ComandaCozinha();


    @Override
    public void buildLanche() {
        comanda.adicionarInstrucao("Montar um hamburguer kids");
    }

    @Override
    public void buildBebida() {
        comanda.adicionarInstrucao("Fazer 1 milkshake pequeno de chocolate");
    }

    @Override
    public void buildAcompanhamento() {
        comanda.adicionarInstrucao("Fritar uma porção de batatas fritas e por um brinde na bandeja");
    }

    @Override
    public void buildSobremesa() {
        comanda.adicionarInstrucao("Pegar uma fatia de bolo de chocolate");
    }

    @Override
    public void buildMolho() {
        comanda.adicionarInstrucao("Separar 2 sachês de maionese");
    }

    @Override
    public Object getProdutoFinal() {
        return comanda;
    }
}
