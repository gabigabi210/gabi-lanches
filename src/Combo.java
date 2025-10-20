public class Combo {
    private String lanche;
    private String bebida;
    private String acompanhamento;
    private String sobremesa;
    private String molho;

    public void setLanche(String lanche){
        this.lanche = lanche;
    }
    public void setBebida(String bebida){
        this.bebida = bebida;
    }
    public void setAcompanhamento(String acompanhamento){
        this.acompanhamento = acompanhamento;
    }

    public void setMolho(String molho) {
        this.molho = molho;
    }

    public void setSobremesa(String sobremesa) {
        this.sobremesa = sobremesa;
    }

    @Override
    public String toString() {
        return "--Seu combo---" +
                "\nLanche: " + lanche +
                "\nBebida: " + bebida +
                "\nAcompanhamento: " + acompanhamento +
                (sobremesa != null ? "\nSobremesa: " + sobremesa : "") +
                (molho != null ? "\nMolho: " + molho : "") +
                "\n--------------";
    }
}
