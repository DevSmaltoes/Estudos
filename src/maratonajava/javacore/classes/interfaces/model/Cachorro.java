package maratonajava.javacore.classes.interfaces.model;

public class Cachorro implements animal,SerVivo {

    @Override
    public void andar() {
        System.out.println("andando");
    }

    @Override
    public void comer() {
        System.out.println("mastigando");
    }

    @Override
    public void EstimativaDeVida() {
        System.out.println("67 anos");
    }

    @Override
    public void Morrer() {
        System.out.println("estou partindo");
    }
}
