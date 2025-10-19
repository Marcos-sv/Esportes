package esporte;

public class Esporte {
    private String nome;
    private int num_integrantes;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getNum_integrantes() {
        return num_integrantes;
    }
    public void setNum_integrantes(int num_integrantes) {
        this.num_integrantes = num_integrantes;
    }

    public Esporte(String nome, int num_integrantes){
        this.nome = nome;
        this.num_integrantes = num_integrantes;
    }

    public String toString(){
        return nome + ", max de jogadores: "+num_integrantes;
    }
}
