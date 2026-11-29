package maratonajava.introdução;
public class condicionais {
    public static void main(String[] args) {
        boolean isNamorando = true;
        if (!isNamorando) {
            System.out.println("tudo nos conformes");
        } else {
            System.out.println("erro, eu sou inamoravel");
        }
        System.out.println("---------------------------------");
        int horario = 19;
        if (horario < 6) {
            System.out.println("vai dormir kkkkkkk");
        } else if (horario >= 6 && horario < 12) {
            System.out.println("de manhã");
        } else if (horario >= 12 && horario < 13) {
            System.out.println("meio dia");
        } else if (horario >= 13 && horario < 18) {
            System.out.println("de tarde");
        } else {
            System.out.println("a mimir");
        }
    }
}
