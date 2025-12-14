package Tema02_ficheros;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

//5.- Añadir texto al final de un archivo existente
//Pide al usuario un texto y añádelo al final del archivo log.txt sin borrar lo anterior. (modo append)
public class Ejercicio05  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ruta = "carpeta_ficheros\\log.txt";

        System.out.println("Escribe el texto que quieres añadir al final del archivo:");
        String texto = sc.nextLine();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))) {
            bw.write(texto);
            bw.newLine();
            System.out.println("Texto añadido correctamente a log.txt");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }
}
