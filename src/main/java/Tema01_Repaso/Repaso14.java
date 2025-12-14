package Tema01_Repaso;

import java.io.File;
import java.util.Scanner;

//9.- Borra un archivo solo si el usuario confirma por consola (S/N). Usa delete() y valida
//resultado.
public class Repaso14 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Indícame la ruta del archivo que quieras borrar:");
        File f = new File(sc.nextLine().trim());

        if (!f.exists()) {
            System.out.println("Error: el archivo no existe.");
        } else {
            System.out.println("¿Quieres borrar el archivo? (s/f):");
            String respuesta = sc.nextLine();
            if (!confirmar(respuesta)) {
                System.out.println("Operación cancelada por el usuario.");
            } else {
                if (f.delete()) {
                    System.out.println("El archivo fue borrado exitosamente.");
                } else {
                    System.out.println("Hubo un error: no se pudo borrar el archivo.");
                }
            }
        }
    }

    public static boolean confirmar(String entrada) {
        entrada = entrada.trim().toLowerCase();
        return entrada.equals("s");
    }
}