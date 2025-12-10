import java.util.Scanner;

public class ConversorUnidades {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Pedir el valor numérico
        System.out.print("Ingrese un valor numérico: ");
        double valor = entrada.nextDouble();

        // Mostrar menú de opciones
        System.out.println("Seleccione una opción de conversión:");
        System.out.println("1. Kilómetros a Millas");
        System.out.println("2. Centígrados a Fahrenheit");
        System.out.println("3. Metros a Pies");

        int opcion = entrada.nextInt();

        // Usar switch para ejecutar la conversión
        switch (opcion) {
            case 1:
                double millas = valor * 0.621371;
                System.out.println(valor + " km = " + millas + " mi");
                break;

            case 2:
                double fahrenheit = (valor * 9.0 / 5.0) + 32;
                System.out.println(valor + " °C = " + fahrenheit + " °F");
                break;

            case 3:
                double pies = valor * 3.28084;
                System.out.println(valor + " m = " + pies + " ft");
                break;

            default:
                System.out.println("Opción inválida. Intente nuevamente.");
        }

        entrada.close();
    }
}
