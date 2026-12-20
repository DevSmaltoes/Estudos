package maratonajava.javacore.exceptions.tryy;

public class Exceptions02 {
    public static void main(String[] args) {
        System.out.println(divisao(2, 0));
    }

    /**
     * método para dividir
     * @param b não pode ser 0
     * @return double
     * @throws IllegalArgumentException
     */
    public static double divisao(double a, double b) throws IllegalArgumentException {
        if(b == 0) {
            throw new IllegalArgumentException("valores definidos como 0, isso não é legal");
        }
        return a/b;
    }

}
