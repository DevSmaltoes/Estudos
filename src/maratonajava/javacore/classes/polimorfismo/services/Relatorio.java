package maratonajava.javacore.classes.polimorfismo.services;

import maratonajava.javacore.classes.polimorfismo.model.Notebook;
import maratonajava.javacore.classes.polimorfismo.model.Produto;

public class Relatorio {
    public static void RelatorioDoProduto(Produto produto) {
        System.out.println("relatório para produto");
        System.out.println("nome: "+produto.getNome());
        System.out.println("valor: "+produto.getValor());
        System.out.println("imposto: "+produto.Imposto());

        if(produto instanceof Notebook) {
            Notebook note = (Notebook) produto;
            System.out.println("vida util: "+note.getVidaUtil());
        }

        System.out.println();
    }
}
