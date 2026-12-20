package maratonajava.javacore.classes.interfaces.model;

public class Cobra implements animal,SerVivo {

    @Override
    public void andar() {
        System.out.println("rastejando");
    }

    @Override
    public void comer() {
        System.out.println("decepando suas presas, colocando veneno na carne, e sugando as proteinas"); //eu não sei como uma cobra  come
    }

    @Override
    public void EstimativaDeVida() {
        System.out.println("10 anos");
    }
}
