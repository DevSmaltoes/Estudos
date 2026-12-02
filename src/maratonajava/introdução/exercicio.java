package maratonajava.introdução;

public class exercicio {
    public static void main(String[] args) {
        double salarioAnual = 25000;
        double primeiraFaixa = 9.70 / 100;
        double segundaFaixa = 37.35 / 100;
        double terceiraFaixa = 49.50 / 100;
        double imposto;

        if (salarioAnual <= 34712) {
            imposto = salarioAnual * primeiraFaixa;
        } else if (salarioAnual >= 34712 && salarioAnual <= 68507) {
            imposto = salarioAnual * segundaFaixa;
        } else {
            imposto = salarioAnual * terceiraFaixa;
        }
        System.out.println(imposto);
    }
}
