public class Habito {
    private String nome;
    private boolean concluidoHoje;

    public Habito(){}

    public Habito(String nome){
        this.nome = nome;
        this.concluidoHoje = false;
    }

    public void marcarConcluido(){
        this.concluidoHoje = true;
    }

    public void resetarDia(){
        this.concluidoHoje = false;
    }

    public boolean isConcluidoHoje(){
        return concluidoHoje;
    }

    public String getNome(){
        return nome;
    }




}
