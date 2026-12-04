import  java.util.Scanner;
public class Ejercicio30 {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int primerDia = 0;
    int segundoDia = 0;
    int primeraHora;
    int segundaHora;
    String primerDiaString;
    String segundoDiaString;
    String nombrePrimerDia = "";
    String nombreSegundoDia = "";
    boolean datosCorrectos = true;
    // Recogida de datos /////////////////////////////////////
    do {
    System.out.println("\nPor favor, introduzca la primera hora.");
    System.out.print("Día: ");
    primerDiaString = scanner.nextLine();
    System.out.print("Hora: ");
    primeraHora = Integer.parseInt(scanner.nextLine());
    switch(primerDiaString) {
        case "lunes", "1" -> {
            primerDia = 1;
            nombrePrimerDia = "lunes";
        }
        case "martes", "2" -> {
            primerDia = 2;
            nombrePrimerDia = "martes";
        }
        case "miercoles", "3" -> {
            primerDia = 3;
            nombrePrimerDia = "miercoles";
        }
        case "jueves", "4" -> {
            primerDia = 4;
            nombrePrimerDia = "jueves";
        }
        case "viernes", "5" -> {
            primerDia = 5;
            nombrePrimerDia = "viernes";
        }
        case "sabado", "6" -> {
        primerDia = 6;
        nombrePrimerDia = "sabado";
        }
        case "domingo", "7" -> {
        primerDia = 7;
        nombrePrimerDia = "domingo";
        }
        default -> primerDia = 0;
    }
    System.out.println("Por favor, introduzca la segunda hora.");
    System.out.print("Día: ");
    segundoDiaString = scanner.nextLine();
    System.out.print("Hora: ");
    segundaHora = Integer.parseInt(scanner.nextLine());
    switch(segundoDiaString) {
        case "lunes", "1" -> {
            segundoDia = 1;
            nombreSegundoDia = "lunes";
        }
        case "martes", "2" -> {
            segundoDia = 2;
            nombreSegundoDia = "martes";
        }
        
        case "miercoles", "3" -> {
            segundoDia = 3;
            nombreSegundoDia = "miercoles";
        }
        case "jueves", "4" -> {
            segundoDia = 4;
            nombreSegundoDia = "jueves";
        }
        case "viernes", "5" -> {
        segundoDia = 5;
        nombreSegundoDia = "viernes";
        }
        case "sabado", "6" -> {
        segundoDia = 6;
        nombreSegundoDia = "sabado";
        }
        case "domingo", "7" -> {
        segundoDia = 7;
        nombreSegundoDia = "domingo";
        }
        default -> segundoDia = 0;
    }
    datosCorrectos = true;
    if (segundoDia <= primerDia) {
        System.out.println("El segundo día debe ser posterior al primero.");
        datosCorrectos = false;
    }
    if ((primerDia == 0) || (segundoDia == 0)) {
        System.out.println("No se ha introducido correctamente el día de la semana.");
        System.out.println("Los días válidos son: lunes, martes, miercoles, jueves y viernes.");
    }
    datosCorrectos = false;
    if ((primeraHora < 0) || (primeraHora > 23) || (segundaHora < 0) || (segundaHora > 23)) {
        System.out.println("No se ha introducido correctamente la hora del día.");
        System.out.println("Las horas válidas están entre 0 y 23.");
        datosCorrectos = false;
    }
    } while (!datosCorrectos);
    // Fin de la recogida de datos ///////////////////////////
    System.out.print("Entre las " + primeraHora + ":00h del " + nombrePrimerDia);
    System.out.print(" y las " + segundaHora + ":00h del " + nombreSegundoDia);
    System.out.println(" hay " + (((segundoDia * 24) + segundaHora)- ((primerDia * 24) + primeraHora)) + " horas.");
    }
}