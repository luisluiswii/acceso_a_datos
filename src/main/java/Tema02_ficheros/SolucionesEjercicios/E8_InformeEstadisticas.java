/*
 * José Manuel Ruiz
 * Ilerna
 */

package Tema02_ficheros.SolucionesEjercicios;

import java.io.*;
public class E8_InformeEstadisticas {
    public static void main(String[] args) {
        int lineas = 0, caracteres = 0, palabras = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("texto.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas++;
                caracteres += linea.length();
                if (!linea.trim().isEmpty()) {
                    String[] trozos = linea.trim().split("\s+");
                    palabras += trozos.length;
                }
            }
        } catch (IOException e) {
            System.out.println("Error leyendo texto.txt: " + e.getMessage());
            return;
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter("informe.txt"))) {
            pw.println("=== INFORME DE TEXTO ===");
            pw.println("Líneas:      " + lineas);
            pw.println("Palabras:    " + palabras);
            pw.println("Caracteres:  " + caracteres);
            System.out.println("Generado informe.txt");
        } catch (IOException e) {
            System.out.println("Error escribiendo informe.txt: " + e.getMessage());
        }
    }
}
