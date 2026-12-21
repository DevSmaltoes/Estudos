package maratonajava.javacore.exceptions.tryy;

public class Exceptions03 {
    public static void main(String[] args) {
        teste();
    }
    
    public static void teste() {
        try {
            throw new RuntimeException("sla");
        } catch (IllegalCallerException e) {
            System.out.println("erro de IllegalCallerException");
        } catch (IllegalAccessError | RuntimeException e) {
            System.out.println("erro de "+e.toString());
        }
    }
}
