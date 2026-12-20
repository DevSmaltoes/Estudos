package maratonajava.javacore.classes.interfaces.model;

public interface SerVivo {
    void EstimativaDeVida();

    default public void Morrer() {
        System.out.println("morri");
    }
}
