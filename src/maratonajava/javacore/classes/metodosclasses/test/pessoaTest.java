package maratonajava.javacore.classes.MetodosClasses.test;

import maratonajava.javacore.classes.MetodosClasses.models.pessoa;

public class pessoaTest {
    public static void main(String[] args) {
        pessoa pessoa = new pessoa();
        
        //para definir o nome/idade, usa-se o SET
        pessoa.setNome("Davi Alves");
        pessoa.setIdade(15);

        //para pegar o valor, GET
        int idade = pessoa.getIdade(); //retorna a idade
        System.out.println(pessoa.getNome()); //imprime o nome normal também
        System.out.println(idade);
    }
}
  