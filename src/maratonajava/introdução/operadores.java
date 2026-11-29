package maratonajava.introdução;

public class operadores {
    public static void main(String[] args) {
        int n1 = 14;
        int n2 = 9;
        System.out.println("matematicaaaaaaaaaaaa");
        System.out.println(n1 + n2);
        System.out.println(n1 - n2);
        System.out.println(n1 * n2);
        System.out.println(n1 / (double) n2);
        System.out.println(n1 % n2);
        System.out.println("--------RELACIONAIS--------------------------");
        System.out.println("n1 é maior que n2: "+ (n1 > n2));
        System.out.println("n1 é menor que n2: "+ (n1 < n2));
        System.out.println("n1 é igual a n2: "+ (n1 == n2));
        System.out.println("n1 é diferente de n2: "+ (n1 != n2));
        System.out.println("--------LOGICOS------------------------------");
        boolean  comida = false;
        boolean garotas = false;
        boolean amigos = true;
        boolean QueroSair = comida == true && garotas == false && amigos == true || comida == false && garotas == false && amigos == true;
        System.out.println("A festa tem comida? "+comida);
        System.out.println("A festa vai ter garotas? "+garotas);
        System.out.println("meus amigos vão estar lá? "+amigos);
        System.out.println("eu quero sair? "+ QueroSair);
    }
}
