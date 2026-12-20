package maratonajava.javacore.classes.classes.test;

import maratonajava.javacore.classes.classes.model.carro;

public class CarroTest {
    public static void main(String[] args) {
        carro c1 = new carro();
        carro c2 = new carro();
        c1.Nome = "Fiat";
        c1.Modelo = "Uno";
        c1.Ano = 2015;
        c2.Nome = "Ferrai";
        c2.Modelo = "Bilionario idk";
        c2.Ano = 2027;

        System.out.println(c1.Nome + " "+c1.Modelo+" "+c1.Ano);
        System.out.println(c2.Nome + " "+c2.Modelo+" "+c2.Ano);
    }
}
