package co.edu.cesde.easyFood.utilidades;

import java.util.InputMismatchException;
import java.util.Scanner;

// Clase para leer datos del teclado de forma segura
// Si el usuario escribe algo inválido, no se daña el programa
// muestra error y vuelve a pedir el dato
// Validaciones de tipo: aseguramos que cada dato tenga el tipo correcto
// Manejo de excepciones: usamos try-catch para capturar errores
public class FormValidador {

    // Scanner static: una sola instancia compartida en toda la app
    private static final Scanner sc = new Scanner(System.in);

    // Lee un número entero, vuelve a pedir si el usuario escribe mal
    public static int leerInt(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = sc.nextInt();
                sc.nextLine();  // Limpia el salto de línea pendiente
                return valor;
            } catch (InputMismatchException e) {
                // el usuario escribió algo que no es número
                System.out.println("Error: debe ingresar un número entero");
                sc.nextLine();  // Limpia el dato inválido
            }
        }
    }

    // Lee un número decimal
    public static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valor = sc.nextDouble();
                sc.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Error: debe ingresar un número decimal");
                sc.nextLine();
            }
        }
    }

    // Lee un texto (no puede estar vacío)
    public static String leerString(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = sc.nextLine().trim();  // trim() quita espacios al inicio/final
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println("Error: el campo no puede estar vacío");
        }
    }

    // Lee un booleano (true/false)
    public static boolean leerBoolean(String mensaje) {
        while (true) {
            System.out.print(mensaje + " (true/false): ");
            String valor = sc.nextLine().trim().toLowerCase();
            if (valor.equals("true")) return true;
            if (valor.equals("false")) return false;
            System.out.println("Error: debe escribir 'true' o 'false'");
        }
    }
}
