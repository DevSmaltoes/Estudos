package maratonajava.javacore.polimorfismo.model;

public class Notebook extends Computador{
    private static final double IMPOSTO = 0.5;

    public Notebook(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double Imposto() {
        return this.valor * IMPOSTO;
    }
    
    
}
