import java.util.Scanner;

public class SumaRango {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Pedir los valores A y B
        System.out.print("Ingrese el inicio del rango (A): ");
        int A = entrada.nextInt();

        System.out.print("Ingrese el fin del rango (B): ");
        int B = entrada.nextInt();

        // Validar que A <= B
        if (A > B || A < 0 || B < 0) {
            System.out.println("Error: asegúrese de que A ≤ B y ambos sean positivos.");
        } else {
            int suma = 0;

            // Ciclo for para sumar todos los números del rango
            for (int i = A; i <= B; i++) {
                suma += i;
            }

            // Mostrar el resultado
            System.out.println("La suma de los números entre " + A + " y " + B + " es: " + suma);
        }

        entrada.close();
    }
}

