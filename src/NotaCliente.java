public class NotaCliente {
    private StringBuilder detalhes = new StringBuilder();
    private double total = 0.0;

    public void adicionarItem(String item, double preco) {
        detalhes.append(item + "............... R$" + preco + "\n");
        total += preco;
    }
    @Override
    public String toString(){
        return "\n===== NOTA FISCAL (CLIENTE) =====" +
                "\n" + detalhes.toString() +
                "---------------------------------" +
                String.format("\nTOTAL A PAGAR: ....... R$ %.2f", total) +
                "\n=================================\n";
    }
}
