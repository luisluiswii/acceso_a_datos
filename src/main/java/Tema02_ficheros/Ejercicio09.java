package Tema02_ficheros;

import java.io.*;
import java.util.Scanner;
/*
9.- Reemplazar palabras en un archivo
    Crea un programa que lea texto.txt, reemplace todas
    las apariciones de una palabra (por ejemplo, “error” por “acierto”)
    y guarde el resultado en resultado.txt.
 */

public class Ejercicio09 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\texto.txt");
        File resultado = new File("carpeta_ficheros\\resultado.txt");
        Scanner sc = new Scanner(System.in);

        System.out.println("Que palabra deseas modificar: ");
        String palabra = sc.nextLine();
        System.out.println("Dime la palabra por la que quieres modificarla: ");
        String palabraModificada = sc.nextLine();
        StringBuilder contenido = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.replaceAll("(?i)" + palabra, palabraModificada);
                contenido.append(line).append(System.lineSeparator());
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }


        try (BufferedWriter bw = new BufferedWriter(new FileWriter(resultado))) {
            bw.write(contenido.toString());
            System.out.println("Archivo resultado.txt creado y modificado correctamente");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }
}
