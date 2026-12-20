package maratonajava.javacore.classes.associacao.test;

import java.util.concurrent.ThreadLocalRandom;
import java.util.Scanner;

public class ScannerTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String pergunta;
        String[] resposta = { "SIM", "Não" };
        int i = 0;

        System.out.println("--- ESCREVA UMA PERGUNTA, E EU RESPONDEREI COM SIM OU NÃO ---");
        while (i <= 10) {
            pergunta = input.nextLine();
            String RandomNumber = resposta[ThreadLocalRandom.current().nextInt(resposta.length)];

            System.out.println("RESPOSTA: " + RandomNumber);

            i++;
        }
        input.close();
    }
}
