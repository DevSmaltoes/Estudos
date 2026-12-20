package maratonajava.javacore.classes.exerciciofinalle.model;

public abstract class Produto implements Tributavel{
    public static int ProdutosCriados = 0;
    public static final double IMPOSTO_DEFAULT = 0.2;
    protected String nome;
    protected double preco;
    
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        ProdutosCriados++;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Produto [ nome= " + nome + ", preco= " + preco + ", hashCode()= " + hashCode() + " ]";
    }
}
