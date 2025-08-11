import java.util.Scanner;

public class Main {

    static double[] temperaturas = new double[7];
    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        System.out.println("Control de Temperaturas Diarias");
        System.out.println("-------------------------------");

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Ingresar temperaturas");
            System.out.println("2. Mostrar todas las temperaturas");
            System.out.println("3. Mostrar temperatura maxima");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");

            opcion = teclado.nextInt();

            if(opcion == 1) {
                ingresarTemperaturas();
            }
            else if(opcion == 2) {
                mostrarTemperaturas();
            }
            else if(opcion == 3) {
                mostrarMaxima();
            }
            else if(opcion == 4) {
                System.out.println("Adios!");
            }
            else {
                System.out.println("Opcion incorrecta");
            }

        } while(opcion != 4);
    }

    public static void ingresarTemperaturas() {
        System.out.println("\nIngrese las temperaturas de la semana:");

        for(int i = 0; i < 7; i++) {
            System.out.print("Dia " + (i+1) + ": ");
            temperaturas[i] = teclado.nextDouble();
        }

        System.out.println("Temperaturas guardadas!");
    }

    public static void mostrarTemperaturas() {
        System.out.println("\nTemperaturas de la semana:");

        for(int i = 0; i < 7; i++) {
            System.out.println("Dia " + (i+1) + ": " + temperaturas[i]);
        }
    }

    public static void mostrarMaxima() {
        double max = temperaturas[0];
        int dia = 1;

        for(int i = 1; i < 7; i++) {
            if(temperaturas[i] > max) {
                max = temperaturas[i];
                dia = i + 1;
            }
        }

        System.out.println("\nTemperatura maxima: " + max);
        System.out.println("Dia: " + dia);

        // Usar metodos sobrecargados
        mostrarMaxima(max);
        mostrarMaxima(max, dia);
    }

    // Metodo sobrecargado 1
    public static void mostrarMaxima(double temp) {
        System.out.println("La maxima es: " + temp);
    }

    // Metodo sobrecargado 2
    public static void mostrarMaxima(double temp, int dia) {
        System.out.println("La maxima es: " + temp + " en el dia " + dia);
    }
}