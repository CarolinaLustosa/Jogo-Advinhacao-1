import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args){
        Random generator = new Random();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Vamos iniciar o jogo!");
        int opcao = 1;

        while (opcao != 0){
            System.out.println("Escolha o nivel de dificuldade do jogo: (Digite 0 para encerrar).");
            System.out.println("1- Facil: de 0 a 20.");
            System.out.println("2- Medio: de 0 a 50.");
            System.out.println("3- Dificil: de 0 a 100.");

            opcao = scanner.nextInt();

            int limite = 0;
            switch (opcao){
                case 1:
                    limite = 20;
                    break;
                case 2:
                    limite = 50;
                    break;
                case 3:
                    limite = 100;
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Numero invalido.");
                    break;
            }

            if (limite > 0){
                int num = generator.nextInt(limite + 1);

                System.out.println("Voce tem 3 tentativas, boa sorte!");
                for (int i = 0; i < 3; i++){
                    System.out.println("Tentativa: " + (i + 1) + " de 3:");
                    int palpite = scanner.nextInt();
                    if (palpite == num){
                        System.out.println("Acertou, o numero digitado foi: " + palpite + " e o numero secreto e: " + num);
                        break;
                    } else {
                        if (palpite < num){
                            System.out.println("O numero secreto e maior...");
                        } else {
                            System.out.println("O numero secreto e menor...");
                        }
                    }
                    if (i == 2){
                        System.out.println("Nao foi dessa vez. O numero secreto era: " + num);
                    }
                }
            }
        }
        scanner.close();
    }

}

