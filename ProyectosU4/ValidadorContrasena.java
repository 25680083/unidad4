import java.util.Scanner;

public class ValidadorContrasena {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Contraseña estática definida
        final String CONTRASENA = "ingenieria2025";

        int intentos = 0;
        boolean acceso = false;

        // Ciclo while con máximo de 3 intentos
        while (intentos < 3 && !acceso) {
            System.out.print("Introduzca la contraseña: ");
            String input = entrada.nextLine();

            if (input.equals(CONTRASENA)) {
                System.out.println("Acceso concedido");
                acceso = true; // salir del ciclo
            } else {
                intentos++;
                if (intentos < 3) {
                    System.out.println("Contraseña incorrecta. Intente nuevamente.");
                }
            }
        }

        // Si agotó los intentos sin éxito
        if (!acceso) {
            System.out.println("Acceso denegado. Contacte a soporte.");
        }

        entrada.close();
    }
}

