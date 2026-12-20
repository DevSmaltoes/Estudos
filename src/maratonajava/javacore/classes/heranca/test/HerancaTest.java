package maratonajava.javacore.classes.heranca.test;

import maratonajava.javacore.classes.heranca.model.Jogador;
import maratonajava.javacore.classes.heranca.model.Mago;
import maratonajava.javacore.classes.heranca.model.Pocoes;
import maratonajava.javacore.classes.heranca.model.Mago.magias;

public class HerancaTest {
    public static void main(String[] args) {
        System.out.println("-------------------------");
        Mago mago = new Mago("Ratunabatata", 10, Pocoes.RAPIDEZ, magias.FOGO);
        mago.LancarMagia();

        System.out.println(mago); //sempre que imprimimos mago, ele sempre faz o método toString
        System.out.println("desenvolvedor do paranaue todo: "+Jogador.DESENVOLVEDOR_DO_JOGO); //como o atributo é estatico, ele não é acesso pelo objeto, e sim pela classe
        System.out.println("-------------------------");

        System.out.println(magias.FOGO);
    }
}
