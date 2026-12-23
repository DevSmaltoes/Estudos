package maratonajava.javacore.classes.MetodosClasses.test;

import maratonajava.javacore.classes.MetodosClasses.models.estudante2;
import maratonajava.javacore.classes.MetodosClasses.models.impressora;

public class estudanteTest {

    public static void main(String[] args) {
        estudante2 aluno = new estudante2(); //faz referencia a um objeto em mémoria
        estudante2 aluno2 = new estudante2(); //faz referencia a um objeto em mémoria
        impressora uno = new impressora(); //objeto obsoleto e inutil que não removerei pq demorou pra fazer

        aluno.nome =  "Davi";
        aluno.idade = 15;
        aluno.sexo =  'M';

        aluno2.nome =  "Gerisvaldo";
        aluno2.idade = 67;
        aluno2.sexo =  'M';
        
        //já sabe como funciona
        uno.imprime(aluno);
        uno.imprime(aluno2);

        //faz a mesma coisa, mas de maneira melhor, e a outra faz referência ao objeto mémoria (o mesmo de alunoo)
        //caso eu faça uma alteração no objeto de referência que está sendo passado em uno ele mudára o valor, pois é uma referência
        //pipis
        aluno.imprime();
        
        aluno2.imprime();
    }
}
