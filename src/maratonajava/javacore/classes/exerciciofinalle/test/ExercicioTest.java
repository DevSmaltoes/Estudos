package maratonajava.javacore.classes.exerciciofinalle.test;

import maratonajava.javacore.classes.exerciciofinalle.model.Cliente;
import maratonajava.javacore.classes.exerciciofinalle.model.Computador;
import maratonajava.javacore.classes.exerciciofinalle.model.FormaDePagamento;
import maratonajava.javacore.classes.exerciciofinalle.model.MicroOndas;
import maratonajava.javacore.classes.exerciciofinalle.model.Notebook;
import maratonajava.javacore.classes.exerciciofinalle.model.Pedido;
import maratonajava.javacore.classes.exerciciofinalle.model.Produto;
import maratonajava.javacore.classes.exerciciofinalle.services.Relatorio;

public class ExercicioTest {
    public static void main(String[] args) {
        Computador computador = new Computador("PC Gamer", 3000.0, 0.25, "RTX 4060");
        Notebook notebook = new Notebook("Notebook", 2500.0, 0.30);
        notebook.setPlacaDeVideo("RTX 4050");
        MicroOndas microOndas = new MicroOndas("Micro-ondas", 700.0, 0.15);
        System.out.println();
        
        
        Produto[] produtos = { computador, notebook, microOndas };

        System.out.println("--- RELATORIOS ---");
        Relatorio relatorio = new Relatorio();
        for (Produto produto : produtos) {
            relatorio.GerarRelatorio(produto);
            System.out.println();
        }

        System.out.println();

        Cliente cliente = new Cliente("Davi", 20, null);
        Pedido pedido = new Pedido(produtos, cliente);
        cliente.setPedido(pedido);

        System.out.println("--- ASSOCIACAO ---");
        System.out.println("Cliente do pedido: " + pedido.getCliente().getNome());
        System.out.println("Cliente associado ao pedido: " + (pedido.getCliente() == cliente));
        System.out.println("Pedido associado ao cliente: " + (cliente.getPedido() == pedido));

        System.out.println();

        System.out.println("--- PAGAMENTO PELA INTERFACE ---");
        FormaDePagamento formaDePagamento = pedido;
        formaDePagamento.PagarPix();
        formaDePagamento.PagarCartao();

        System.out.println();

        System.out.println("--- CONTADOR ---");
        System.out.println("Produtos criados: " + Produto.ProdutosCriados);

        System.out.println();

        System.out.println("--- TOTAL DO PEDIDO ---");
        pedido.CalcularTotal(produtos, 1);
    }
}
