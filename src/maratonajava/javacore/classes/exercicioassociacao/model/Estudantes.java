package maratonajava.javacore.classes.exercicioassociacao.model;

public class Estudantes {
    private String nome;
    private int idade;
    private Seminarios seminario;
    private Professor professor;

    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.idade);
        if (seminario == null)
            return;
        System.out.println(this.seminario);
    }

    public Estudantes() {

    }

    public Estudantes(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public Estudantes(String nome, int idade, Seminarios seminario) {
        this(nome, idade);
        this.seminario = seminario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Seminarios getSeminario() {
        return seminario;
    }

    public void setSeminario(Seminarios seminario) {
        this.seminario = seminario;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

}
