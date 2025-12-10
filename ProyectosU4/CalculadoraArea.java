import java.util.Scanner;

public class CalculadoraArea {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Mostrar menú
        System.out.println("Seleccione una opción:");
        System.out.println("1. Calcular área de un círculo");
        System.out.println("2. Calcular área de un rectángulo");

        int opcion = entrada.nextInt();
        double area = 0;

        // Usar switch para decidir la figura
        switch (opcion) {
            case 1:
                System.out.print("Ingrese el radio del círculo: ");
                double radio = entrada.nextDouble();
                area = Math.PI * Math.pow(radio, 2);
                System.out.println("Área del círculo = " + area);
                break;

            case 2:
                System.out.print("Ingrese la base del rectángulo: ");
                double base = entrada.nextDouble();
                System.out.print("Ingrese la altura del rectángulo: ");
                double altura = entrada.nextDouble();
                area = base * altura;
                System.out.println("Área del rectángulo = " + area);
                break;

            default:
                System.out.println("Opción inválida.");
                entrada.close();
                return; // salir del programa
        }

        // Condicional para verificar si el área es mayor o menor que 100
        if (area > 100) {
            System.out.println("El área es mayor que 100 unidades cuadradas.");
        } else {
            System.out.println("El área es menor o igual que 100 unidades cuadradas.");
        }

        entrada.close();
    }
}
