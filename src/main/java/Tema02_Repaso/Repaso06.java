package Tema02_Repaso;

import java.io.*;
import java.util.Scanner;

/*
    4.- Escribir frases desde consola en un archivo
    Pide al usuario que introduzca frases por teclado y escríbelas en salida.txt.

    El programa termina al introducir la palabra FIN.
 */
public class Repaso06 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\salida.txt");
        Scanner sc = new Scanner(System.in);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
            String frase;
            System.out.println("Escribe frases para guardar en el archivo. Escribe 'FIN' para terminar:");

            while(true){
                frase = sc.nextLine().trim();
                if (frase.equalsIgnoreCase("fin")){
                    break;
                }
                bw.write(frase);
                bw.newLine();
            }
            System.out.println("Frases introducidas correctamente");
        }catch(IOException e){
            System.out.println("Hubo un error: " + e );
        }

    }
}
