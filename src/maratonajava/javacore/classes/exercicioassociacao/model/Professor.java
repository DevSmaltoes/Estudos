package maratonajava.javacore.classes.ExercicioAssociacao.model;

public class Professor {
    private String nome;
    private String especialidade;
    private Seminarios[] seminarios;
    private Estudantes[] estudantes;
    private Local local;

    public void imprime() {
        System.out.println("------------");
        for (Seminarios seminarios2 : seminarios) {
            System.out.println("Titulo: "+seminarios2.getTitulo());
            System.out.println("lugar: "+seminarios2.getLugar());
        }
        for (int i = 0; i < estudantes.length; i++) {
            System.out.print(estudantes[i].getNome() + " idade ");
            System.out.println(estudantes[i].getIdade());
        }
        System.out.println(local.getLocal());
        System.out.println(this.nome);
    }

    public Professor() {

    }

    public Professor(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public Professor(String nome, String especialidade, Seminarios[] seminarios) {
        this(nome, especialidade);
        this.seminarios = seminarios;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public Seminarios[] getSeminarios() {
        return seminarios;
    }

    public void setSeminarios(Seminarios[] seminarios) {
        this.seminarios = seminarios;
    }

    public Estudantes[] getEstudantes() {
        return estudantes;
    }

    public void setEstudantes(Estudantes[] estudantes) {
        this.estudantes = estudantes;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

}
