public class NotaClassicPedidoBuilder implements PedidoBuilder {
    private NotaCliente nota = new NotaCliente();
    @Override
    public void buildLanche() {
        nota.adicionarItem("Pastel de Frango", 12.0);
    }

    @Override
    public void buildBebida() {
        nota.adicionarItem("Refrigerante (lata)", 5.00);
    }

    @Override
    public void buildAcompanhamento() {
        nota.adicionarItem("Batata Frita (média)", 7.00);
    }

    @Override
    public void buildSobremesa() {
        nota.adicionarItem("Bolo de pote", 4.50);
    }

    @Override
    public void buildMolho() {
        nota.adicionarItem("Ketchup", 0.0);
    }

    public Object getProdutoFinal(){
        return nota;
    }
}
