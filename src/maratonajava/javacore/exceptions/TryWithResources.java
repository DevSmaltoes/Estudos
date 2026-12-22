package maratonajava.javacore.exceptions;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResources {
    public static void main(String[] args) {
        Teste(false);
    }

    public static void Teste(boolean error) {
        try (BufferedReader leitor = new BufferedReader(new FileReader("src\\maratonajava\\javacore\\exceptions\\tryy\\teste.txt"))) {
            if(error) {
                throw new TesteException("resenhax");
            }

            String linha;
            while ((linha = leitor.readLine()) != null) {
                System.out.println(linha);
            }

        } catch (FileNotFoundException e) {
            System.out.println("arquivo não encontrado");
        }  catch (TesteException e) {
            System.out.println(e.getMessage());
            System.out.println("67 42, moranguete abacatudo");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
