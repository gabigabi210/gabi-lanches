public interface PedidoBuilder {
    void buildLanche();
    void buildBebida();
    void buildAcompanhamento();
    void buildSobremesa();
    void buildMolho();
    Object getProdutoFinal();
}
