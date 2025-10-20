public class NotaPedidoKidsBuilder implements PedidoBuilder {
    NotaCliente nota = new NotaCliente();


    @Override
    public void buildLanche() {
        nota.adicionarItem("Hamburguer Kids", 12.4);
    }

    @Override
    public void buildBebida() {
        nota.adicionarItem("Milkshake pequeno de chocolate", 8.6);
    }

    @Override
    public void buildAcompanhamento() {
        nota.adicionarItem("Batata Frita com brinde", 12.2);
    }

    @Override
    public void buildSobremesa() {
        nota.adicionarItem("Fatia de bolo de chocolate", 6.2);
    }

    @Override
    public void buildMolho() {
        nota.adicionarItem("Maionese", 0.0);
    }

    @Override
    public Object getProdutoFinal() {
        return nota;
    }
}
