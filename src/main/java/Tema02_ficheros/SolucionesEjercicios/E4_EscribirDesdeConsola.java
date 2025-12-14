/*
 * José Manuel Ruiz
 * Ilerna
 */

package Tema02_ficheros.SolucionesEjercicios;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
public class E4_EscribirDesdeConsola {
    public static void main(String[] args) {
        /*
        Java se encarga de cerrar automáticamente esos recursos al final del bloque, aunque ocurra una excepción
        Esto solo funciona con objetos que implementan la interfaz AutoCloseable (como Scanner, FileWriter, PrintWriter, FileReader, etc.).
        */
        try (Scanner sc = new Scanner(System.in);
            PrintWriter pw = new PrintWriter(new FileWriter("salida.txt"))) {
            System.out.println("Escribe líneas. Teclea FIN para terminar.");
            while (true) {
                String linea = sc.nextLine();
                if ("FIN".equalsIgnoreCase(linea.trim())) break;
                pw.println(linea);
            }
            System.out.println("Guardado en salida.txt");
        } catch (IOException e) {
            System.out.println("Error escribiendo salida.txt: " + e.getMessage());
        }
    }
}
