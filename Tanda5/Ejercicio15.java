import java.util.Scanner;
public class Ejercicio15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double base;
        double exponente;
        double resultado = 1;
        System.out.println("Este programa calcula la potencia de un número.");
        System.out.print("Introduzca la base: ");
        base = scanner.nextDouble();
        System.out.print("Introduzca el exponente: ");
        exponente = scanner.nextDouble();
        for (int i = 0; i < Math.abs(exponente); i++) {
            resultado *= base;
            System.out.println((i + 1) + ": " + resultado);
        }
        System.out.println("El resultado es " + resultado);
    }
}