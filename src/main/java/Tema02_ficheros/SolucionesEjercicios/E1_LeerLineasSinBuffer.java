/*
 * José Manuel Ruiz
 * Ilerna
 */
package Tema02_ficheros.SolucionesEjercicios;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class E1_LeerLineasSinBuffer {
    public static void main(String[] args) {
        try {
            // Abre el archivo texto.txt
            File archivo = new File("texto.txt");
            Scanner lector = new Scanner(archivo);

            // Lee el archivo línea por línea
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                System.out.println(linea);
            }

            // Cierra el lector
            lector.close();

        } catch (FileNotFoundException e) {
            System.out.println("El archivo no fue encontrado.");
            e.printStackTrace();
        }
    }
}
