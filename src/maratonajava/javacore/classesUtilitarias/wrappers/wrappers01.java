package maratonajava.javacore.classesUtilitarias.wrappers;

public class wrappers01 {
    public static void main(String[] args) {
        Byte n1 = 110;
        Short n2 = 19017;
        Integer n3 = 218921;
        Long n4 = 8728929191279L;
        Float n5 = 9789217.127F;
        Double n6 = 67127812.71892178912;
        Character n7 = 92;
        Boolean bol = true;

        Number[] array = { n1, n2, n3, n4, n5, n6 };

        for(Number num : array) {
            System.out.println(num);
        }
        System.out.println(n7);
        System.out.println(bol);
        Character.isUpperCase(67);
    }
}
