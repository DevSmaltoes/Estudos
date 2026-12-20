package maratonajava.javacore.classes.exerciciofinalle.model;

public class Notebook extends Computador{
    private double imposto;

    public Notebook(String nome, double preco, double imposto) {
        super(nome, preco);
        this.imposto = imposto;
    }

    public Notebook(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double CalcularImposto() {
        if (imposto == 0.0) return this.preco * IMPOSTO_DEFAULT;
        return this.preco * imposto;
    }
}