import java.util.Random;
import java.util.Scanner;


public class JogoSecreto {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        Random random = new Random();

        int numeroGerado= new Random().nextInt(100);
        int tentativa= 5;
        boolean acertou= false;

        System.out.println("Bem-vindo ao Jogo de Advinhação do Número Secreto!");
        System.out.println("Para começarmos, tente advinhar o número entre 0 e 99, você tem o total de  " + tentativa + "tentativas");
        int num= leitura.nextInt();

        for (int i = 1; i <= tentativa; i++){
            System.out.println("O numero de tentativas " + i + ": " );
            int chute= leitura.nextInt();

            if (chute == numeroGerado) {
                System.out.println("Parabens voce acertou o número secreto!!");
                acertou = true;
                break;
            }else if (chute < numeroGerado) {
                System.out.println("O numero secreto é maior ");

            }else{
                System.out.println("O numero secreto é menor");


                }

            }
            if (!acertou){
                System.out.println("O numero de tentativas acabou! Fim de jogo! O numero era: " + numeroGerado);
            }
        }


        }

