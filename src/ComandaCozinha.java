import java.util.ArrayList;
import java.util.List;

public class ComandaCozinha {
    private List<String> instrucoes = new ArrayList<>();
    public void adicionarInstrucao(String i){
        instrucoes.add(i);
    }
    @Override
    public String toString(){
        StringBuilder s = new StringBuilder();
        s.append("Comanda \n");
        s.append("Montar combo\n");
        for (int i = 0; i < instrucoes.size(); i++){
            s.append((i + 1)).append(". ").append(instrucoes.get(i)).append("\n");
        }
        s.append("-----------");
        return s.toString();
    }
 }
