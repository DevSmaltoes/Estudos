package maratonajava.introdução;

public class exercicioRepeticao {
    public static void main(String[] args) {
        double valorCarro = 30000;
        double parcela = 1;
        while (valorCarro / (parcela + 1) >= 1000){
            parcela++;
        }
        System.out.println("você pode parcelar em "+parcela+" vezes sem juros");
        System.out.println("valor da parcela "+valorCarro / parcela);
    }
}
