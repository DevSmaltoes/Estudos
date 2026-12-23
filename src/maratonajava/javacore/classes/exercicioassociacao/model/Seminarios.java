package maratonajava.javacore.classes.ExercicioAssociacao.model;

public class Seminarios {
    private String Titulo;
    private Estudantes[] estudantes;
    private Local lugar;
    private Professor professor;

    public Seminarios() {
        
    }

    public Seminarios(String titulo, Estudantes[] estudantes, Local lugar) {
        this.Titulo = titulo;
        this.estudantes = estudantes;
        this.lugar = lugar;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
    }

    public Estudantes[] getEstudantes() {
        return estudantes;
    }

    public void setEstudantes(Estudantes[] estudantes) {
        this.estudantes = estudantes;
    }

    public Local getLugar() {
        return lugar;
    }
    
    public void setLugar(Local lugar) {
        this.lugar = lugar;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

}
