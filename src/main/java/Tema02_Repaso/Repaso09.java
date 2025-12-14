package Tema02_Repaso;

import java.io.*;
import java.util.Scanner;

/*
    7.- Leer un archivo y mostrar solo las líneas que contengan una palabra
    Pide una palabra al usuario y muestra por consola solo las líneas del
   archivo texto.txt que la contengan (sin distinción de mayúsculas).
 */
public class Repaso09 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\texto.txt");
        Scanner sc = new Scanner(System.in);
        try(BufferedReader br = new BufferedReader(new FileReader(f))){
            System.out.println("Dime la palabra que quieres leer: ");
            String linea;
            String palabra = sc.nextLine();
            var cont = 0;
            while((linea = br.readLine()) != null){
                if(linea.trim().contains(palabra)){
                    System.out.println(linea);
                    cont++;
                }
            }
            System.out.println("contador palabra: " + palabra);
            System.out.println("cont: " + cont);
        }catch (IOException e){
            System.out.println("Hubo un error: " + e );
        }
    }
}
