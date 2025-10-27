
import java.util.Scanner;


public class main {
    public static void main(String[] args)  {

        Scanner sc = new Scanner(System.in);

        GerenciadorHabitos habitos = new GerenciadorHabitos();



        while (true){
            System.out.println("\n---Gerenciador de Hábitos---");
            System.out.println("1. Cadastrar Habito");
            System.out.println("2. Listar Habitos");
            System.out.println("3. Marcar como concluido");
            System.out.println("4. Ver Progresso");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção");

            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Qual nome do Habito? ");
                    sc.nextLine();
                    String nome = sc.nextLine();
                    habitos.adicionarHabito(nome);
                    System.out.println("Hábito " + nome + " cadastrado com sucesso");
                    break;
                case 2:
                    System.out.println("Listagem de Hábitos");
                    habitos.listarHabitos();
                    System.out.println("Fim da lista");
                    break;
                case 3:
                    habitos.listarHabitos();
                    System.out.println("Qual hábito você concluiu? ");
                    int habitoConcluido = sc.nextInt();
                    habitos.marcarConcluido(habitoConcluido - 1);
                    System.out.println("Parábens, você concluiu um hábito, continue assim!!!");
                    break;
                case 4:
                    System.out.println("Você completou " + Math.round(habitos.calcularProgresso()) + "% dos seus hábitos hoje");
                    break;
                case 5:
                    System.out.println("Programa encerrado!");
                    sc.close();
                    return;
                default:
                    System.out.println("Numero invalido!");

            }
        }










    }
    }