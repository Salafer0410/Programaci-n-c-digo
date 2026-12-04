import java.util.Scanner;

public class Ejercicio35 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Por favor, introduzca la altura de la X: ");
        int alturaIntroducida = s.nextInt();
        String relleno = "*";
        int altura = 1;
        int i;
        int espaciosPorDelante = alturaIntroducida - 1;
        int espaciosInternos = 0;
        if (alturaIntroducida <= 3) {
            System.out.println("La altura introducida no es válida.");
        } else {
            while (altura < alturaIntroducida) {
                // inserta espacios delante
                for (i = 1; i <= espaciosPorDelante; i++) {
                    System.out.print(" "    );
                }
                // pinta la línea
                System.out.print(relleno);
                for (i = 1; i < espaciosInternos; i++) {
                    System.out.print(" ");
                }
                if (altura>1) {
                    System.out.print(relleno);
                }
                System.out.println();
                altura++;
                espaciosPorDelante--;
                espaciosInternos += 2;
            } // while ////////////////////////////

        }
        while (altura < alturaIntroducida) {
            // inserta espacios delante
            for (i = 1; i <= espaciosPorDelante; i++) {
                System.out.print(" "    );
            }
            // pinta la línea
            System.out.print(relleno);
            for (i = 1; i < espaciosInternos; i++) {
                System.out.print(" ");
            }
            if (altura>1) {
                System.out.print(relleno);
            }
            System.out.println();
            altura++;
            espaciosPorDelante--;
            espaciosInternos += 2;
        } // while ////////////////////////////

        
    }
}