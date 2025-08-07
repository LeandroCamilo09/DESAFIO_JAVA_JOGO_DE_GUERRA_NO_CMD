import java.util.InputMismatchException;
import java.util.Scanner;
public class Fases {
    String titulo;
    String opcao1;
    String opcao2;
    String opcao3;
    String resposta1;
    String resposta2;
    String resposta3;

    public Fases(String titulo, String opcao1, String opcao2, String opcao3, String resposta1, String resposta2, String resposta3) {
        this.titulo = titulo;
        this.opcao1 = opcao1;
        this.opcao2 = opcao2;
        this.opcao3 = opcao3;
        this.resposta1 = resposta1;
        this.resposta2 = resposta2;
        this.resposta3 = resposta3;
    }

    public void iniciarFase(){
        Scanner scanner= new Scanner(System.in);
        // FASE 1
        System.out.println(titulo);
        System.out.println();
        System.out.println("1 - " + opcao1);
        System.out.println("2 - " + opcao2);
        System.out.println("3 - " + opcao3);
        System.out.println("Escolhe logo antes que tome bala: ");

        // LOOP PARA OBTER A RESPOTA
        while (true){
            try{
                int resposta = scanner.nextInt();

                if (resposta == 0 || resposta > 3) {
                    System.out.println("TA ZOANDO NÉ? OPÇÃO ERRADA, ANTA!!");
                    System.out.println("Escolhe logo antes que tome bala:");
                } else if (resposta == 1) {
                    System.out.println(resposta1);
                    System.out.println();
                    break;
                } else if (resposta == 2) {
                    System.out.println(resposta2);
                    System.out.println();
                    break;
                } else if (resposta == 3) {
                    System.out.println(resposta3);
                    System.out.println();
                    break;
                }
            }catch (InputMismatchException e){
                System.out.println("VOCÊ DIGITOU LETRA OU SÍMBOLO, SEU JUMENTO!");
                System.out.println("DIGITA UM NÚMERO DE 1 A 3, ANTES QUE EU PERCA A PACIÊNCIA:");
                scanner.nextLine();
            }

        }
    }
}
