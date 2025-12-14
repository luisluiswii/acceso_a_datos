/*
 * José Manuel Ruiz
 * Ilerna
 */

package Tema02_ficheros.SolucionesEjercicios;

import java.io.*;
import java.util.Scanner;
public class E9_ReemplazarPalabras {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in);
             BufferedReader br = new BufferedReader(new FileReader("texto.txt"));
             PrintWriter pw = new PrintWriter(new FileWriter("resultado.txt"))) {
            System.out.print("Palabra a reemplazar: ");
            String origen = sc.nextLine();
            System.out.print("Reemplazar por: ");
            String destino = sc.nextLine();
            String linea;
            while ((linea = br.readLine()) != null) {
                pw.println(linea.replace(origen, destino));
            }
            System.out.println("Generado resultado.txt con reemplazos.");
        } catch (IOException e) {
            System.out.println("Error procesando archivos: " + e.getMessage());
        }
    }
}