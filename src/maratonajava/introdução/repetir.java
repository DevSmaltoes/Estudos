package maratonajava.introdução;

public class repetir {
    public static void main(String[] args) {
        int cont = 0;
        while(cont <= 100) {
            System.out.println(cont++);
        }
        System.out.println("------------------------------");
        do {
            System.out.println(--cont);
        } while (cont > 0);
        System.out.println("------------------------------");
        for (cont = 0; cont <= 1000; cont++) {
            System.out.println("davi, o melhor programador do Brasil");
        }
    }
}
