package maratonajava.javacore.exerciciofinalle.services;

import maratonajava.javacore.exerciciofinalle.model.Computador;
import maratonajava.javacore.exerciciofinalle.model.Produto;

public class Relatorio {
    public void GerarRelatorio(Produto produto) {
        System.out.println("--- RELATORIO DE "+produto.getNome().toUpperCase()+" ---");
        System.out.println("preço: "+produto.getPreco());
        System.out.println("imposto: "+produto.CalcularImposto());
        if(produto instanceof Computador comp) {
            System.out.println("placa de video: "+comp.getPlacaDeVideo());
        }
    }
}
