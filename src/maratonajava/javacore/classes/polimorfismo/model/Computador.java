package maratonajava.javacore.classes.polimorfismo.model;

public class Computador extends Produto{
    private static final double IMPOSTO = 0.2;

    public Computador(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double Imposto() {
        return valor * IMPOSTO;
    }
}
