package maratonajava.introdução;

public class switchi {
    public static void main(String[] args) {
        char sexo = 'f';
        switch(sexo) {
            case 'h':
                System.out.println("tu é homi");
                break;
            case 'f':
                System.out.println("tu e mulher");
                break;
            default:
                System.out.println("tu é um dinossauro");
        }
        System.out.println("---------------------------------------");
        byte dia = 3;
        switch(dia) {
            case 2, 3, 4, 5, 6:
                System.out.println("dia util");
                break;
            case 7, 1:
                System.out.println("fim de semana");
                break;
            default:
                System.out.println("dia invalido");
                break;
        }
        
    }
}
