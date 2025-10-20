import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem-vindo à Gabi Lanches!");
        System.out.println("Escolha uma opção:");
        System.out.println("1 - Combo Clássico");
        System.out.println("2 - Combo Vegano");
        System.out.println("3 - Combo kids");
        System.out.println("4 - Monte seu próprio combo");

        int escolha = scanner.nextInt();
        scanner.nextLine();
        switch (escolha){
            case 1:
                PedidoBuilder notaBuilderClassic = new NotaClassicPedidoBuilder();
                Director directorNotaClassic = new Director(notaBuilderClassic);
                directorNotaClassic.montarCombo();
                NotaCliente nota = (NotaCliente) directorNotaClassic.getProduto();

                PedidoBuilder comandaBuilderClassic = new ComandaClassicPedidoBuilder();
                Director directorComandaClassic = new Director(comandaBuilderClassic);
                directorComandaClassic.montarCombo();

                ComandaCozinha comanda = (ComandaCozinha) directorComandaClassic.getProduto();
                System.out.println("Pedido do combo classico");
                System.out.println(nota);
                System.out.println(comanda);
                break;
            case 2:
                PedidoBuilder notaBuilderVegano = new NotaPedidoVeganoBuilder();
                Director directorNotaVegano = new Director(notaBuilderVegano);
                directorNotaVegano.montarCombo();
                NotaCliente notaVegano = (NotaCliente) directorNotaVegano.getProduto();

                PedidoBuilder comandaVeganoBuilder = new ComandaPedidoVeganoBuilder();
                Director directorComandaVegano = new Director(comandaVeganoBuilder);
                directorComandaVegano.montarCombo();
                ComandaCozinha comandaVegano = (ComandaCozinha) directorComandaVegano.getProduto();
                System.out.println("Pedido do combo vegano");
                System.out.println(notaVegano);
                System.out.println(comandaVegano);
                break;
            case 3:
                PedidoBuilder notaBuilder = new NotaPedidoKidsBuilder();
                Director directorNotaKids = new Director(notaBuilder);
                directorNotaKids.montarCombo();
                NotaCliente notaKids = (NotaCliente) directorNotaKids.getProduto();

                PedidoBuilder comandaKidsBuilder = new ComandaPedidoKidsBuilder();
                Director directorComandaKids = new Director(comandaKidsBuilder);
                directorComandaKids.montarCombo();
                ComandaCozinha comandaKids = (ComandaCozinha) directorComandaKids.getProduto();
                System.out.println("Pedido do combo kids");
                System.out.println(notaKids);
                System.out.println(comandaKids);
                break;
            case 4:
                System.out.println("Vamos montar o seu combo!");
                PedidoCliente pedidoCliente = new PedidoCliente();
                PedidoBuilder notaPersonalizadaBuilder = new NotaPersonalizadaBuilder(pedidoCliente);
                Director directorNotaPersonalizada = new Director(notaPersonalizadaBuilder);
                directorNotaPersonalizada.montarCombo();
                NotaCliente notaPersonalizada = (NotaCliente) notaPersonalizadaBuilder.getProdutoFinal();

                PedidoBuilder comandaPersonalizadaBuilder = new ComandaPersonalizadaBuilder(pedidoCliente);
                Director directorComandaPersonalizada = new Director(comandaPersonalizadaBuilder);
                directorComandaPersonalizada.montarCombo();
                ComandaCozinha comandaPersonalizada = (ComandaCozinha) comandaPersonalizadaBuilder.getProdutoFinal();
                System.out.println("Pedido personalizado finalizado!!!");
                System.out.println(notaPersonalizada);
                System.out.println(comandaPersonalizada);
                break;
            default:
                System.out.println("Opção inválida!");
        }
        System.out.println("Obrigada pela preferência!!!");

    }

}
