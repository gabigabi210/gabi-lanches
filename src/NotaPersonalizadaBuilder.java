import java.util.Scanner;

public class NotaPersonalizadaBuilder implements PedidoBuilder {
    private NotaCliente nota = new NotaCliente();
    private PedidoCliente pedidoCliente;

     public NotaPersonalizadaBuilder(PedidoCliente pedidoCliente){
         this.pedidoCliente = pedidoCliente;
     }
    @Override
    public void buildLanche() {
        if (pedidoCliente.isIncluirLanche()){
            nota.adicionarItem(pedidoCliente.getTipoLanche(), pedidoCliente.getPrecoLanche());
        }
    }

    @Override
    public void buildBebida() {
        if (pedidoCliente.isIncluirBebida()){
            nota.adicionarItem(pedidoCliente.getTipoBebida(), pedidoCliente.getPrecoBebida());
        }

    }

    @Override
    public void buildAcompanhamento() {
        if (pedidoCliente.isIncluirAcompanhamento()){
            nota.adicionarItem(pedidoCliente.getTipoAcompanhamento(), pedidoCliente.getPrecoAcompanhamento());
        }
    }

    @Override
    public void buildSobremesa() {
        if (pedidoCliente.isIncluirSobremesa()){
            nota.adicionarItem(pedidoCliente.getTipoSobremesa(), pedidoCliente.getPrecoSobremesa());
        }
    }

    @Override
    public void buildMolho() {
        if (pedidoCliente.isIncluirMolho()){
            nota.adicionarItem(pedidoCliente.getTipoSobremesa(), pedidoCliente.getPrecoMolho());
        }
    }

    @Override
    public Object getProdutoFinal() {
        return nota;
    }
}
