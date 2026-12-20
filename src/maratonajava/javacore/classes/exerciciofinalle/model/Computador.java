package maratonajava.javacore.classes.exerciciofinalle.model;

public class Computador extends Produto{
    private double imposto;
    private String PlacaDeVideo;

    public Computador(String nome, double preco, double imposto, String placaDeVideo) {
        super(nome, preco);
        this.imposto = imposto;
        PlacaDeVideo = placaDeVideo;
    }

    public Computador(String nome, double preco, double imposto) {
        super(nome, preco);
        this.imposto = imposto;
    }

    public Computador(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double CalcularImposto() {
        if (imposto == 0.0) return this.preco * IMPOSTO_DEFAULT;
        return this.preco * imposto;
    }

    public String getPlacaDeVideo() {
        return PlacaDeVideo;
    }

    public void setPlacaDeVideo(String placaDeVideo) {
        PlacaDeVideo = placaDeVideo;
    }
}
