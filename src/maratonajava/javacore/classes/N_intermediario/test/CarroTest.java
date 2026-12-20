package maratonajava.javacore.classes.N_intermediario.test;

import maratonajava.javacore.classes.N_intermediario.model.Carro;

public class CarroTest {
    public static void main(String[] args) {
        //como velocidadeLimite não é do objeto, e sim da classe, podemos vê-lo, sem ter um objeto, pois é da classe
        System.out.println("Velocidade Limite da classe Carro "+Carro.GetVelocidadeLimite());
        Carro c1 = new Carro("Fiat", 2011); //objeto carro
        Carro c2 = new Carro("mcqueen", 2067);
        c1.imprime();
        c2.imprime();
        Carro.setVelocidadeLimite(120);
        c1.imprime();
        c2.imprime();
    }
}
