package maratonajava.javacore.classes.polimorfismo.test;

import maratonajava.javacore.classes.polimorfismo.model.Celular;
import maratonajava.javacore.classes.polimorfismo.model.Computador;
import maratonajava.javacore.classes.polimorfismo.model.Notebook;
import maratonajava.javacore.classes.polimorfismo.services.Relatorio;

public class PolimorfismoTest {
    public static void main(String[] args) {
        Computador computador = new Computador("Pc Ultra high for Gamers", 1000.0);
        Celular celular = new Celular("xiaomi redmi 15 c", 1200.0);
        Notebook note = new Notebook("Lenovo ideaPad 1500", 10000.0, 12);
        //ao invés de criar um método especifico para cada produto, criamos um método que passa uma classe génerica, e como celular e computador SÃOum produto, e possuem os atributos especificos, ocorre tudo normal 
        Relatorio.RelatorioDoProduto(celular);
        Relatorio.RelatorioDoProduto(computador);

        //leia readme
        Relatorio.RelatorioDoProduto(note);
    }
}
