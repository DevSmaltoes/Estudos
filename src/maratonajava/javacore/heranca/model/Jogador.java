package maratonajava.javacore.heranca.model;

public abstract class Jogador extends Object{
    public static final String DESENVOLVEDOR_DO_JOGO = "Smaltoes"; //modificador final, não pode ser alterado
    protected String nome;
    protected int vida;
    private Pocoes poção;

    //métodos sobreescritos ou overrides, o toString é da classe object e aqui, está sendo sobreescrita
    @Override
    public String toString() {
        return "nome: "+this.nome+"\nvida: "+this.vida+"\npoção: "+poção+"\nPoçãoInt: "+poção.getValor();
    }

    public Jogador(String nome, int vida, Pocoes poção) {
        this.nome = nome;
        this.vida = vida;
        this.poção = poção;
    }
    
    public void atacar() {
        System.out.println(this.nome+" atacou");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public Pocoes getPoção() {
        return poção;
    }

    public void setPoção(Pocoes poção) {
        this.poção = poção;
    }
}
