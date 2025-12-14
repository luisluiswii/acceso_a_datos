/*
 * José Manuel Ruiz
 * Ilerna
 */

package Tema02_ficheros.SolucionesEjercicios;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
public class E5_AppendLog {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in);
             PrintWriter pw = new PrintWriter(new FileWriter("log.txt", true))) {
            System.out.print("Texto a añadir a log.txt: ");
            String linea = sc.nextLine();
            pw.println(linea);
            System.out.println("Añadido al final de log.txt");
        } catch (IOException e) {
            System.out.println("Error escribiendo log.txt: " + e.getMessage());
        }
    }
}
