package maratonajava.javacore.classes.N_intermediario.test;

import maratonajava.javacore.classes.N_intermediario.model.anime;

public class AnimeTest {
    public static void main(String[] args) {
        anime anime = new anime("hiroshima-San e Nagazakis", "kwai", "miguels", 67, 2); //precisa dos parâmetros
        anime.imprime(anime);
    }
}
