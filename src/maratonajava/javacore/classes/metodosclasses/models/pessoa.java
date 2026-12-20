package maratonajava.javacore.classes.metodosclasses.models;

public class pessoa {
    /*
    modificadores de acesso:
    public, pode ser acessado por fora👍
    private, não pode ser acessado por fora👎
    */
    private String nome;
    private int idade;

    //normalmente, para colocar o nome, se usa o método (criar) SET
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    //para retornar o valor nome/idade, se usa o método GET (pegar)
    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }
}
