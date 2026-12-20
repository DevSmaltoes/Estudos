package maratonajava.javacore.classes.heranca.model;

public enum Pocoes {
    VIDA(1),
    FORÇA(2),
    RAPIDEZ(3),
    RESISTÊNCIA(4);

    private int valor;

    private Pocoes(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}
