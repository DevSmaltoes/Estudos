package maratonajava.javacore.classesUtilitarias.String;

public class String01 {
    public static void main(String[] args) {
        String name = "Davi";
        String name2 = "miguel";
        String name3 = new String("miguel");

        System.out.println("valor de nome é igual a nome2: "+name.equals(name2)); //false,, o valor dos objetos
        System.out.println("nome aponta para o mesmo objeto em mémoria que nome2: "+ (name == name2)); //compara se eles apontam para a mesma referência

        String nameConcat = name.concat(" alves");

        System.out.println("name é igual a Davi alves: "+name.equals("Davi alves"));
        System.out.println("nameConcat: "+nameConcat);
        System.out.println("nameConcat é igual a Davi alves: "+nameConcat.equals("Davi alves"));
        System.out.println("name3 faz referência ao mesmo valor que name2: "+(name2 == name3.intern()));

        System.out.println();
        System.out.println("--- outros métodos para String ---");
        System.out.println();

        System.out.println("Miguel toLowerCase: "+name2.toLowerCase());
        System.out.println("Miguel toUpperCase: "+name2.toUpperCase());
        System.out.println("Miguel no index 2: "+name2.charAt(2));
        System.out.println("Número de index/letras de Miguel: "+name2.length());
        System.out.println("replace 'm' para 'n' em Miguel: "+name2.replace('m', 'n'));
    }
}
