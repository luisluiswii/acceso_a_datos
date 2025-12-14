/*
 * José Manuel Ruiz
 * Ilerna
 */

package Tema02_ficheros.SolucionesEjercicios;

import java.io.*;
public class E3_CopiarArchivo {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("origen.txt"));
             BufferedWriter bw = new BufferedWriter(new FileWriter("copia.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                bw.write(linea);
                bw.newLine();
            }
            System.out.println("Copia completada en copia.txt");
        } catch (IOException e) {
            System.out.println("Error copiando archivo: " + e.getMessage());
        }
    }
}
