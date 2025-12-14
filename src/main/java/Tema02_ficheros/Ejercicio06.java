package Tema02_ficheros;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

//6.- Escribir un archivo con formato usando PrintWriter
//Crea un archivo datos.txt y escribe varias líneas con el siguiente formato:
//
//
//Nombre: Ana - Edad: 22
//Nombre: Luis - Edad: 25
//Nombre: Marta - Edad: 20
//
public class Ejercicio06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File archivo = new File("carpeta_ficheros\\datos.txt");

        try (PrintWriter pw = new PrintWriter(archivo)) {
            System.out.println("Introduce nombres y edades. Escribe 'FIN' como nombre para terminar.");

            while (true) {
                System.out.print("Nombre: ");
                String nombre = sc.nextLine().trim();

                if (nombre.equalsIgnoreCase("FIN")) {
                    break;
                }

                System.out.print("Edad: ");
                String edad = sc.nextLine().trim();

                pw.println("Nombre: " + nombre + " - Edad: " + edad);
                pw.println();
            }

            System.out.println("Los datos fueron guardados correctamente en datos.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
    }
}
