package maratonajava.introdução;

public class exercicioRepeticau {
    public static void main(String[] args) {
        double valorTotal = 30000;
        double valorParcela = 0;
        for (int parcela = 1; parcela <= valorTotal; parcela++) {
            valorParcela = valorTotal / parcela;
            if (valorParcela >= 1000) {
                break;
            }
        }
        System.out.println("valor da parcela "+valorParcela);
    }
}
