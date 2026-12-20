package maratonajava.javacore.classes.N_intermediario.model;

public class anime {
    private String nome;
    private String tipo;
    private int episodios;
    private int temporadas;
    private String estudio;

    //bloco de inicialização, é executado antes de construtores
    {
        System.out.println("objeto sendo criado");
    }

    //anteriormente, se fazia varios métodos set, funciona, mas cria muitos métodos
    //ao invés disso, se cria um método INIT
    public void init(String nome, String tipo, int episodios) {
        this.nome = nome; //essa classe vai receber o nome passado em parâmetro
        this.tipo = tipo;
        this.episodios = episodios;
    }

    //SOBRECARGA DE MÉTODOS - criar outro método com o mesmo nome, o que diferencia séra a quantidade de parâmetros (não pode haver ambiguidade)
    public void init(String nome, String tipo, int episodios, int temporadas) {
        this.init(nome, tipo, episodios); //essa mesma classe vai fazer o método init, e vai receber como parâmetro os proprios valores :)
        this.temporadas = temporadas;
    }

    //método INUTIL 👆

    /*
    CONSTRUTORES

    quando se criar um novo objeto (new objeto() ) você pode passar parâmetros criando um método sobrecarregado
    ele PRECISA conter o mesmo nome da classe, não retornar nenhum valor
    o método INIT não é mais necessario se quiser
    */
    
    public anime(String nome, String tipo, int episodios, int temporadas) {
        this.nome = nome;
        this.tipo = tipo;
        this.episodios = episodios;
        this.temporadas = temporadas;
    }

    public anime(String nome, String tipo, String estudio, int episodios, int temporadas) {
        this(nome, tipo, episodios, temporadas);
        this.estudio = estudio;
    }

    //esse construtor é chamado quando não á parâmetros
    public anime() {
        System.out.println("construtor sem argumentos");
    }

    public void imprime(anime nome) {
        System.out.println(nome.nome);
        System.out.println(nome.tipo);
        System.out.println(nome.episodios);
        System.out.println(nome.temporadas);
    }

    //isso permanece em código, se quiser mudar apenas um valor
    //métodos SET e GET ficam no final do código
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }
    
    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }
    //------------------------------------------------------------------------------------------------------------
    public String getNome() {
        return this.nome;
    }

    public String getTipo() {
        return this.tipo;
    }

    public int getEpisodios() {
        return this.episodios;
    }

    public int getTemporadas() {
        return temporadas;
    }

    public String getEstudio() {
        return estudio;
    }

}
