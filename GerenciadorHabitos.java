import java.util.ArrayList;

public class GerenciadorHabitos {

    private ArrayList<Habito> habitos = new ArrayList<>();

    public void adicionarHabito(String nome){
        habitos.add(new Habito(nome));
    }

    public void listarHabitos(){
        for(int i = 0; i < habitos.size(); i++){
            Habito h = habitos.get(i);
            System.out.println((i + 1) + ". " + h.getNome() +
                    (h.isConcluidoHoje() ? " (concluido)" : " (pendente)"));
        }
    }

    public void marcarConcluido(int indice){
        if (indice >= 0 && indice < habitos.size()) {
            habitos.get(indice).marcarConcluido();
        }
    }

    public double calcularProgresso(){
        int concluidos = 0;
        for (Habito h : habitos){
            if (h.isConcluidoHoje()) concluidos++;
        }
        return habitos.isEmpty() ? 0 : (concluidos * 100.0 / habitos.size());
    }


}
