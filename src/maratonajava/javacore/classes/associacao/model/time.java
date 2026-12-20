package maratonajava.javacore.classes.associacao.model;

public class time {
    private String nome;
    private jogador[] jogadores = new jogador[12];

    public time(String nome) {
        this.nome = nome;
    }

    public time (String nome, jogador[] jogadorNome) {
        this.nome = nome;
        for (int i = 0; i < jogadorNome.length; i++) {
            this.jogadores[i] = jogadorNome[i];
        } 
    }

    public void imprime() {
        System.out.println(this.nome);
        for (jogador jogador : jogadores) {
            if (jogador != null) {
                System.out.println(jogador.getNome());
            }
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public jogador[] getJogadores() {
        return jogadores;
    }

    public void setJogadores(jogador[] jogadores) {
        this.jogadores = jogadores;
    }
}
