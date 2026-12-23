package maratonajava.javacore.classes.MetodosClasses.models;

public class calculadora {
    public void soma() {
        System.out.println("soma : "+ (10 + 10));
    }

    public void subtracao() {
        System.out.println("subtração : "+ (10 - 5));
    }

    public double multiplicacao(double n1, double n2) {
        return n1 * n2;
    }

    public double divisao (double n1, double n2){
        return n1 / n2;
    }

    public void somaVarArgs(int... numeros) {
        int soma = 0;
        for(int num : numeros) {
            soma += num;
        }
        System.out.println(soma);
    }
}
