public class Director {
    private PedidoBuilder pedidoBuilder;
    public Director(PedidoBuilder pedidoBuilder){
        this.pedidoBuilder = pedidoBuilder;
    }
    public void montarCombo(){
        pedidoBuilder.buildLanche();
        pedidoBuilder.buildBebida();
        pedidoBuilder.buildAcompanhamento();
        pedidoBuilder.buildSobremesa();
        pedidoBuilder.buildMolho();
    }
    public Object getProduto(){
        return pedidoBuilder.getProdutoFinal();
    }
}
