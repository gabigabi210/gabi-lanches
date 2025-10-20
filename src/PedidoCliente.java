import java.util.Scanner;

public class PedidoCliente {
    private boolean incluirLanche;
    private boolean incluirBebida;
    private boolean incluirAcompanhamento;
    private boolean incluirSobremesa;
    private boolean incluirMolho;

    private String tipoLanche;
    private String tipoBebida;
    private String tipoAcompanhamento;
    private String tipoSobremesa;
    private String tipoMolho;

    private double precoLanche;
    private double precoBebida;
    private double precoAcompanhamento;
    private double precoSobremesa;
    private double precoMolho;

    public PedidoCliente() {
        coletarPedido();
    }

    private void coletarPedido() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== MONTAR SEU PEDIDO PERSONALIZADO ===");

        incluirLanche = perguntarInclusao("lanche", sc);
        if (incluirLanche) {
            tipoLanche = perguntarTipo("lanche", sc);
            precoLanche = perguntarPreco(tipoLanche, sc);
        }

        incluirBebida = perguntarInclusao("bebida", sc);
        if (incluirBebida) {
            tipoBebida = perguntarTipo("bebida", sc);
            precoBebida = perguntarPreco(tipoBebida, sc);
        }

        incluirAcompanhamento = perguntarInclusao("acompanhamento", sc);
        if (incluirAcompanhamento) {
            tipoAcompanhamento = perguntarTipo("acompanhamento", sc);
            precoAcompanhamento = perguntarPreco(tipoAcompanhamento, sc);
        }

        incluirSobremesa = perguntarInclusao("sobremesa", sc);
        if (incluirSobremesa) {
            tipoSobremesa = perguntarTipo("sobremesa", sc);
            precoSobremesa = perguntarPreco(tipoSobremesa, sc);
        }

        incluirMolho = perguntarInclusao("molho extra", sc);
        if (incluirMolho) {
            tipoMolho = perguntarTipo("molho", sc);
            precoMolho = perguntarPreco(tipoMolho, sc);
        }
    }

    private boolean perguntarInclusao(String item, Scanner sc) {
        System.out.print("Deseja incluir " + item + "? (s/n): ");
        return sc.nextLine().toLowerCase().equals("s");
    }

    private String perguntarTipo(String item, Scanner sc) {
        System.out.print("Qual o tipo de " + item + "? ");
        return sc.nextLine();
    }

    private double perguntarPreco(String item, Scanner sc) {
        System.out.print("Qual o preço de " + item + "? R$ ");
        double preco = sc.nextDouble();
        sc.nextLine(); // limpar buffer
        return preco;
    }

    // Getters
    public boolean isIncluirLanche() { return incluirLanche; }
    public boolean isIncluirBebida() { return incluirBebida; }
    public boolean isIncluirAcompanhamento() { return incluirAcompanhamento; }
    public boolean isIncluirSobremesa() { return incluirSobremesa; }
    public boolean isIncluirMolho() { return incluirMolho; }

    public String getTipoLanche() { return tipoLanche; }
    public String getTipoBebida() { return tipoBebida; }
    public String getTipoAcompanhamento() { return tipoAcompanhamento; }
    public String getTipoSobremesa() { return tipoSobremesa; }
    public String getTipoMolho() { return tipoMolho; }

    public double getPrecoLanche() { return precoLanche; }
    public double getPrecoBebida() { return precoBebida; }
    public double getPrecoAcompanhamento() { return precoAcompanhamento; }
    public double getPrecoSobremesa() { return precoSobremesa; }
    public double getPrecoMolho() { return precoMolho; }
}
