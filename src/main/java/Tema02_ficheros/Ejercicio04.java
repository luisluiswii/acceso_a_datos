package Tema02_ficheros;

import java.io.*;
import java.util.Scanner;

//4.- Escribir frases desde consola en un archivo
//Pide al usuario que introduzca frases por teclado y escríbelas en salida.txt.
//
//El programa termina al introducir la palabra FIN.
public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ruta = "C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\src\\main\\java\\Tema02_ficheros\\carpeta_ficheros\\salida.txt";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            String frase;
            System.out.println("Escribe frases para guardar en el archivo. Escribe 'FIN' para terminar:");

            while (true) {
                frase = sc.nextLine();
                if (frase.equalsIgnoreCase("FIN")) {
                    break;
                }
                bw.write(frase);
                bw.newLine(); // para que cada frase quede en una línea
            }

            System.out.println(" Las frases fueron guardadas correctamente en salida.txt");
        } catch (IOException e) {
            System.out.println(" Error al escribir en el archivo: " + e.getMessage());
        }
    }
}
