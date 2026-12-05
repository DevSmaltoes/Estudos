package maratonajava.introdução;

public class arrays {
    public static void main(String[] args) {
        //forma feia de criar um array 👎
        String [] nomes = new String[5];
        nomes[0] = "Davi";
        nomes[1] = "pedro";
        nomes[2] = "maria";
        nomes[3] = "andré";
        nomes[4] = "skibuiditilete";

        //forma bonita de criar um array 👍
        String [] nomes2 = {"vegete", "madimbum sla", "naruto", "sasuke", "luffy", "zoro"};

        for (int index = 0; index < nomes.length; index++) {
            System.out.println(nomes[index]);
        };

        for(String nam : nomes2) {
            System.out.println(nam);
        }
    }
}
