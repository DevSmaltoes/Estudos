package maratonajava.javacore.classes.MetodosClasses.test;

import maratonajava.javacore.classes.MetodosClasses.models.funcionario;

public class funcionarioTest {
    public static void main(String[] args) {
        funcionario trabalhador = new funcionario();
        trabalhador.setNome("enrique");
        trabalhador.setIdade(45);
        trabalhador.setSalario(1.500, 2.700, 3.124);
        trabalhador.imprime();
        trabalhador.mediaSalario();
    }
}