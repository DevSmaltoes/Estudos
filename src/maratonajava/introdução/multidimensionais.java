package maratonajava.introdução;

public class multidimensionais {
    public static void main(String[] args) {
        int [][] array = new int[3][3];
        array[0][0] = 31;
        array[0][1] = 12;
        array[0][2] = 15;

        array[1][0] = 28;
        array[1][1] = 19;
        array[1][2] = 24;

        array[2][0] = 31;
        array[2][1] = 17;
        array[2][2] = 22;
        System.out.println("arrays multidimensionais kskskkksksksksksksksksksksksksk");
        System.out.println("");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.println(array[i][j]);
            }
            System.out.println("---");
        }
        System.out.println("-----------------------------------------");
        for(int[] arrBase : array) {
            for(int num : arrBase) {
                System.out.println(num);
            }
            System.out.println("---");
            
            
        }
    }
}
