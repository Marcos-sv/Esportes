package esporte;

public class Atleta {
    private String nome;
    private float altura;
    private float peso;
    private int num_camisa;

    public Atleta(String nome, float altura, float peso, int num_camisa){
        this.nome = nome;
        this.altura = altura;
        this.peso = peso;
        this.num_camisa = num_camisa;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public float getAltura() {
        return altura;
    }
    public void setAltura(float altura) {
        this.altura = altura;
    }
    public float getPeso() {
        return peso;
    }
    public void setPeso(float peso) {
        this.peso = peso;
    }
    public int getNum_camisa() {
        return num_camisa;
    }
    public void setNum_camisa(int num_camisa) {
        this.num_camisa = num_camisa;
    }

    public String toString(){
        return nome + ", camisa "+ num_camisa+ ", "+altura+" cm, "+peso+" kg";
    }
}
