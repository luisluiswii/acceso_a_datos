/*
 * José Manuel Ruiz
 * Ilerna
 */

package Tema02_ficheros.SolucionesEjercicios;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class E1_LeerLineas {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("texto.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error leyendo texto.txt: " + e.getMessage());
        }
    }
}
