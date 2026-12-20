package maratonajava.javacore.classes.exerciciofinalle.model;

public class Pedido implements FormaDePagamento {
    private Produto[] produtos = new Produto[15];
    private Cliente cliente;

    public Pedido(Produto[] produtos, Cliente cliente) {
        this.produtos = produtos;
        this.cliente = cliente;
    }

    public double CalcularTotal(Produto[] produtos, int MetodoPagamento) {
        double tot = 0;
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i] == null) {
                break;
            }
            tot += produtos[i].getPreco();
        }
        System.out.println("NOTA FISCAL");
        System.out.println();
        System.out.println("itens comprados: ");
        for (Produto produto : produtos) {
            System.out.println(produto);
        }
        System.out.println("Total: " + tot);
        System.out.println();
        if (MetodoPagamento == 1) {
            PagarPix();
        } else {
            PagarCartao();
        }
        return tot;
    }

    public Produto[] getProdutos() {
        return produtos;
    }

    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public void PagarCartao() {
        System.out.println("pagamento realizado com cartão");
    }

    @Override
    public void PagarPix() {
        System.out.println("pagamento realizado com pix");
    }
}
