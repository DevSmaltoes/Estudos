package maratonajava.javacore.exceptions.tryy;

import java.io.File;
import java.io.IOException;

public class Exceptions01 {
    public static void main(String[] args) {
        CriarArquivo();
        System.out.println("texto");
    }

    private static void CriarArquivo() {
        File file = new File("src\\maratonajava\\javacore\\exceptions\\tryy\\teste.txt");

        try {
            boolean isCriado = file.createNewFile();
            System.out.println("arquivo criado "+isCriado);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            System.out.println("execução finalizada");
        }
    } 
}
