import java.util.Scanner;
public class Calculadora {
    public static int somar(int num1, int num2){
        return num1 + num2;
    }

    public static int sub(int num1, int num2){
        return num1 - num2;
    }

    public static int multi(int num1, int num2){
        return num1 * num2;
    }

    public static double div(int num1, int num2){
        return (double) num1/num2;
    }

    public static int exp(int num1, int num2){
        return (int) Math.pow(num1,num2);
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Escolha uma das operações: \n-Soma: 1\n-Subtração: 2\n-Multiplicação: 3\n-Divisão: 4\n-Exponenciação: 5\n\nEscolha: ");
        String operacao = input.next();
        System.out.println("Diga um número: ");
        int num1 = input.nextInt();
        System.out.println("Diga outro número: ");
        int num2 = input.nextInt();

        switch (operacao) {
            case "1" -> {
                System.out.println(num1 + " + " + num2 + " O resultado da soma foi -> " + somar(num1, num2));
            }
            case "2" -> {
                System.out.println(num1 + " - " + num2 + " O resultado da subtração foi -> " + sub(num1, num2));
            }
            case "3" -> {
                System.out.println(num1 + " x " + num2 + " O resultado da multiplicação foi -> " + multi(num1, num2));
            }
            case "4" -> {
                System.out.println(num1 + " : " + num2 + " O resultado da divisão foi -> " + div(num1, num2));
            }
            case "5" -> {
                System.out.println(num1 + " ^ " + num2 + " O resultado da exponenciação é -> " + exp(num1, num2));
            }
        }
    }
}
