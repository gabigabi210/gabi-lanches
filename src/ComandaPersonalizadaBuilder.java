import java.util.Scanner;

public class ComandaPersonalizadaBuilder implements PedidoBuilder {
    private ComandaCozinha comanda = new ComandaCozinha();
    private PedidoCliente pedidoCliente;

    public ComandaPersonalizadaBuilder(PedidoCliente pedidoCliente){
        this.pedidoCliente = pedidoCliente;
    }


    @Override
    public void buildLanche() {
        if (pedidoCliente.isIncluirLanche()){
            comanda.adicionarInstrucao("Preparar: " + pedidoCliente.getTipoLanche() + " conforme especificação do cliente.");
        }
    }

    @Override
    public void buildBebida() {
        if (pedidoCliente.isIncluirBebida()){
            comanda.adicionarInstrucao("Preparar: " + pedidoCliente.getTipoBebida() + " conforme o pedido");
        }
    }

    @Override
    public void buildAcompanhamento() {
        if (pedidoCliente.isIncluirAcompanhamento()){
            comanda.adicionarInstrucao("Preparar: " + pedidoCliente.getTipoAcompanhamento() + " como acompanhamento");
        }
    }

    @Override
    public void buildSobremesa() {
        if (pedidoCliente.isIncluirSobremesa()){
            comanda.adicionarInstrucao("Preparar: " + pedidoCliente.getTipoSobremesa() + " como sobremesa");
        }
    }

    @Override
    public void buildMolho() {
        if (pedidoCliente.isIncluirMolho()){
            comanda.adicionarInstrucao("Adicionar: " + pedidoCliente.getTipoMolho() + " como molho extra");
        }
    }

    @Override
    public Object getProdutoFinal() {
        return comanda;
    }
}
