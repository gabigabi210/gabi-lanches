public class NotaPedidoVeganoBuilder implements PedidoBuilder {
    NotaCliente nota = new NotaCliente();
    @Override
    public void buildLanche() {
        nota.adicionarItem("Hamburguer Vegano", 16.5);
    }

    @Override
    public void buildBebida() {
        nota.adicionarItem("Suco de Laranja", 8.5);
    }

    @Override
    public void buildAcompanhamento() {
        nota.adicionarItem("Anéis de cebola", 12.3);
    }

    @Override
    public void buildSobremesa() {
        nota.adicionarItem("Salada de Frutas", 6.4);
    }

    @Override
    public void buildMolho() {
        nota.adicionarItem("Mostarda", 0.0);
    }

    @Override
    public Object getProdutoFinal() {
        return nota;
    }
}
