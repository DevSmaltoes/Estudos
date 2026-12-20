package maratonajava.javacore.classes.associacao.model;

public class jogador {
    private String nome;
    private CarroJogador carro;
    private time time;

    public void imprime() {
        System.out.println(this.nome);
        if (this.carro != null) {
            System.out.println(carro.getMarca());
        }
        System.out.println("-------------------------");
    }

    public jogador(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public CarroJogador getCarro() {
        return carro;
    }

    public void setCarro(CarroJogador carro) {
        this.carro = carro;
    }

    public time getTime() {
        return this.time;
    }

    public void setTime(time time) {
        this.time = time;
    }
}
