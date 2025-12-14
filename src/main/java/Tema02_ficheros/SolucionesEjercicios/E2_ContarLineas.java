/*
 * José Manuel Ruiz
 * Ilerna
 */

package Tema02_ficheros.SolucionesEjercicios;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class E2_ContarLineas {
    public static void main(String[] args) {
        int contador = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("texto.txt"))) {
            while (br.readLine() != null) contador++;
            System.out.println("El archivo tiene " + contador + " líneas.");
        } catch (IOException e) {
            System.out.println("Error leyendo texto.txt: " + e.getMessage());
        }
    }
}
