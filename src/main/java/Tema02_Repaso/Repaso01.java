package Tema02_Repaso;

import java.io.*;
import java.util.Scanner;

//4.- Escribir frases desde consola en un archivo
//Pide al usuario que introduzca frases por teclado y escríbelas en salida.txt.
//
//El programa termina al introducir la palabra FIN.
public class Repaso01 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            PrintWriter pw = new PrintWriter(new FileWriter("carpeta_ficheros\\salida.txt"));
            System.out.println("Escribe Fin cuando deses terminar el programa");
            while(true) {
              String linea =  sc.nextLine();
              String fin = "fin";
              if (linea.equalsIgnoreCase(fin.trim())) {
                  System.out.println("Fin del programa ");
                  break;
              }
              pw.println(linea);

            }
            pw.close();
    } catch (IOException e) {
            System.out.println("El error fue" + e );;
        }


    }
}
