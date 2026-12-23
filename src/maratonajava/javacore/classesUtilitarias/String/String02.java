package maratonajava.javacore.classesUtilitarias.String;

public class String02 {
    public static void main(String[] args) {
        Long tempI = System.currentTimeMillis();
        ConcatString(50_000);
        Long tempF = System.currentTimeMillis();
        System.out.println("tempo para rodar: "+ (tempF - tempI));
        System.out.println();

        tempI = System.currentTimeMillis();
        ConcatStringBuilder(50_000);
        tempF = System.currentTimeMillis();
        System.out.println("tempo para rodar com StringBuilder: "+ (tempF - tempI));
        System.out.println();
    }

    public static void ConcatString(int tam) {
        String txt = "";
        for (int i = 0; i <= tam; i++) {
            txt += i;
        }
    }

    public static void ConcatStringBuilder(int tam) {
        StringBuilder txt = new StringBuilder();
        for (int i = 0; i <= tam; i++) {
            txt.append(i);
        }
    }
}
