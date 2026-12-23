package maratonajava.javacore.classes.ExercicioAssociacao.test;

import maratonajava.javacore.classes.ExercicioAssociacao.model.Estudantes;
import maratonajava.javacore.classes.ExercicioAssociacao.model.Local;
import maratonajava.javacore.classes.ExercicioAssociacao.model.Professor;
import maratonajava.javacore.classes.ExercicioAssociacao.model.Seminarios;

public class SeminarioMain {
    public static void main(String[] args) {
        Estudantes estudante1 = new Estudantes("Davi Alves", 15);
        Estudantes estudante2 = new Estudantes("Lala", 14);
        Estudantes estudante3 = new Estudantes("Miguel", 15);
        Estudantes estudante4 = new Estudantes("Chistopher Mi-Amar", 40);

        Local local = new Local("Pau da Lima");

        Estudantes[] array = { estudante1, estudante2, estudante3, estudante4 };

        Seminarios seminario = new Seminarios("Como Larpar", array, local);

        Seminarios[] arrayS = { seminario };

        Professor professor = new Professor("Netanihayu", "matar", arrayS);

        estudante1.setSeminario(seminario);
        estudante2.setSeminario(seminario);
        estudante3.setSeminario(seminario);
        estudante4.setSeminario(seminario);

        professor.setEstudantes(array);
        professor.setLocal(local);

        System.out.println("--- SEMINARIO SIMULATOR ---");
        System.out.println("");
        professor.imprime();

    }
}
