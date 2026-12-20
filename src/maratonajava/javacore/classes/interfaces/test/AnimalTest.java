package maratonajava.javacore.classes.interfaces.test;

import maratonajava.javacore.classes.interfaces.model.Cachorro;
import maratonajava.javacore.classes.interfaces.model.Cobra;

public class AnimalTest {
    public static void main(String[] args) {
        Cobra cobra = new Cobra();
        Cachorro cachorro = new Cachorro();

        cobra.andar();
        cobra.comer();

        System.out.println();

        cachorro.andar();
        cachorro.comer();

        System.out.println();

        cobra.EstimativaDeVida();
        cobra.Morrer();

        System.out.println();

        cachorro.EstimativaDeVida();
        cachorro.Morrer();

        System.out.println();
    }
}
