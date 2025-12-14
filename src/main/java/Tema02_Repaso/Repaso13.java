package Tema02_Repaso;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/*
    4.- Escribir frases desde consola en un archivo
    Pide al usuario que introduzca frases por teclado y escríbelas en salida.txt.

    El programa termina al introducir la palabra FIN.
 */
public class Repaso13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File f = new File("carpeta_ficheros\\salida.txt");

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(f))){
            System.out.println("Escribe lo que quieras en el archivo salida si escribes (fin terminara el programa)");

            while (true) {
                String linea = sc.nextLine().trim();
                if (linea.equalsIgnoreCase("fin")) {
                    break;
                }
                bw.write(linea);
                bw.newLine();
            }
            System.out.println("Archivo escrito con éxito.");
        }catch (IOException e){
            System.out.println("Hubo un error: "+ e);
        }
    }
}
