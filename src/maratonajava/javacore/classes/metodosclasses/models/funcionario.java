package maratonajava.javacore.classes.metodosclasses.models;

public class funcionario {
    private String nome;
    private int idade;
    private double[] salario = new double[3];

    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.idade);
        if (salario == null) {
            return;
        }
        for (int i = 0; i < salario.length; i++) {
            System.out.println(salario[i]);
        }
    }

    public void mediaSalario() {
        if (salario == null) {
            return;
        }
        double soma = 0;
        for (int index = 0; index < salario.length; index++) {
            soma += salario[index];
        }
        System.out.println("média dos salarios: " + (soma / salario.length));
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setSalario(double... salario) {
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double[] getSalario() {
        return salario;
    }

}
