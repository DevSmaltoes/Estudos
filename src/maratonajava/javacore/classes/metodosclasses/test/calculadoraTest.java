package maratonajava.javacore.classes.metodosclasses.test;

import maratonajava.javacore.classes.metodosclasses.models.calculadora;

public class calculadoraTest {
    public static void main(String[] args) {
        calculadora calc = new calculadora();
        calc.soma();
        calc.subtracao();
        double n = calc.multiplicacao(10, 5);
        double n2 = calc.divisao(1891, 134);
        System.out.println("multiplicação : "+n);
        System.out.println("divisão : "+n2);
        calc.somaVarArgs(1, 4, 2, 4, 2, 6, 7, 67, 12);

    }
}