package esporte;
import java.util.ArrayList;

public class Equipe {
    private String nome_time;
    private Esporte esporte;
    private ArrayList<Atleta> atletas = new ArrayList<>();

    public String getNome_time() {
        return nome_time;
    }

    public void setNome_time(String nome_time) {
        this.nome_time = nome_time;
    }

    public Equipe(String nome_time, Esporte esporte){
        this.nome_time = nome_time;
        this.esporte = esporte;
        this.atletas = new ArrayList<>();
    }

    public boolean chegouNoMax(){
        if(atletas.size() >= esporte.getNum_integrantes()){
            return true;
        }else{
            return false;
        }
    }

    public boolean addAtleta(Atleta atleta){
        if(chegouNoMax()){
            return false;
        }else{
            atletas.add(atleta);
            return true;
        }
    }

    public boolean remAtleta(String nome, int num_camisa){
        for(Atleta a : atletas){
            if(a.getNome().equals(nome) && a.getNum_camisa() == num_camisa){
                atletas.remove(a);
                return true;
            }
        }
        return false;
    }

    public void mostarTime(){
        esporte.toString();
        for(int i=0; i<atletas.size(); i++){
            System.out.println("Jogador "+(i+1)+":");
            System.out.println(atletas.get(i).toString());
        }
    }
}
