package maratonajava.javacore.classes.N_intermediario.model;

//leia README para entender

public class Carro {
    private String marca;
    private int ano;
    private static int VelocidadeLimite = 240;

    static {
        System.out.println("Classe criada");
        System.out.println("-----------------------------------------");
    }

    {
        System.out.println("-----------------------------------------");
        System.out.println("classe instânciada");
    }

    public Carro(String marca, int ano) {
        this.marca = marca;
        this.ano = ano;
    }

    public void imprime() {
        //this, se refere ao OBJETO
        System.out.println("-----------------------------------------");
        System.out.println(this.marca);
        System.out.println(this.ano);
        System.out.println(Carro.VelocidadeLimite); //velocidadeLimite agora é da classe do carro, não do objeto 
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }
 
    public static void setVelocidadeLimite(int velocidadeLimite) {
        System.out.println("-----------------------------------------");
        System.out.println("Valor de velocidade Limite da  classe Carro alterada");
        Carro.VelocidadeLimite = velocidadeLimite; //todos dá classe carro, terão a veriavel de classe velocidadeLimite alterada
    }

    public static int GetVelocidadeLimite() {
        return Carro.VelocidadeLimite; //retorna a velocidade limite da classe Carro
    }
}
