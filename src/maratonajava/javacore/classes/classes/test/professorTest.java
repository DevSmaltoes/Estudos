package maratonajava.javacore.classes.classes.test;

import maratonajava.javacore.classes.classes.model.professor;

public class professorTest {
    public static void main(String[] args) {
        professor prof = new professor();
        prof.nome = "claudio";
        prof.idade = 30;
        prof.sexo = 'm';
        System.out.println("nome: "+prof.nome+" idade: "+prof.idade+" sexo: "+prof.sexo);
    }
}
