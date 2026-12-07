package maratonajava.javacore.classes.test;

import maratonajava.javacore.classes.model.Estudante;

public class EstudanTest {
    public static void main(String[] args) {
        Estudante estudante = new Estudante();
        estudante.name = "Davi alves";
        estudante.idade = 15;
        estudante.sexo = 'm';
        System.out.println(estudante.name);
        System.out.println(estudante.idade);
        System.out.println(estudante.sexo);
    }
}
