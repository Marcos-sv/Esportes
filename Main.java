package esporte;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Esporte esporte = new Esporte("Futebol", 11);
        Equipe equipe = new Equipe("flamengo", esporte);

        int opcao;
        do{
            System.out.println("----Menu----");
            System.out.println("op 0 - sair");
            System.out.println("op 1 - adicionar atleta");
            System.out.println("op 2 - remover atleta");
            System.out.println("op 3 - listar atletas");

            opcao = sc.nextInt();
            switch (opcao) {
                case 0:
                    System.out.println("Saindo...");
                    break;
                case 1:
                    sc.nextLine();
                    System.out.println("Escreva o nome do jogador:");
                    String nome = sc.nextLine();
                    System.out.println("Numero da camisa:");
                    int num = sc.nextInt();
                    System.out.println("Altura:");
                    float alt = sc.nextFloat();
                    System.out.println("Peso:");
                    float pe = sc.nextFloat();

                    equipe.addAtleta(new Atleta(nome, alt, pe, num));
                    break;
                case 2:
                    sc.nextLine();
                    System.out.println("Nome do jogador a ser removido");
                    String name = sc.nextLine();
                    System.out.println("Numero do jogador:");
                    int nu = sc.nextInt();

                    equipe.remAtleta(name, nu);
                    break;
                case 3:
                    System.out.println("-----------------------------");
                    System.out.println(esporte.toString());
                    System.out.println("Lista dos jogadores do "+equipe.getNome_time()+":");
                    equipe.mostarTime();
                    System.out.println("-----------------------------");
                    break;
                default:
                    break;
            }
        }while(opcao != 0);
        sc.close();
    }
}
