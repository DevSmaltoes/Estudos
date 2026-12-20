package maratonajava.javacore.classes.associacao.test;

import maratonajava.javacore.classes.associacao.model.CarroJogador;
import maratonajava.javacore.classes.associacao.model.jogador;
import maratonajava.javacore.classes.associacao.model.time;

public class jogadorTest {
    public static void main(String[] args) {
        jogador j1 = new jogador("Mario");
        jogador j2 = new jogador("Boules");
        jogador j3 = new jogador("nabucodonossor");

        CarroJogador c1 = new CarroJogador("Ferrari");
        CarroJogador c2 = new CarroJogador("Lanborghini");
        CarroJogador c3 = new CarroJogador("miguelito Carritos");

        jogador[] array = { j1, j2, j3 };

        time time = new time("Bahia", array);

        j1.setCarro(c1);
        j2.setCarro(c2);
        j3.setCarro(c3);

        j1.setTime(time);
        j2.setTime(time);
        j3.setTime(time);


        for (jogador j : array) {
            j.imprime();
        }

        time.imprime();
    }
}
