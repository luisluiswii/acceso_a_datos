package Tema02_Repaso;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/*
    7.- Leer un archivo y mostrar solo las líneas que contengan una palabra
    Pide una palabra al usuario y muestra por consola solo las líneas del
   archivo texto.txt que la contengan (sin distinción de mayúsculas).
 */
public class Repaso12 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\texto.txt");
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la palabra que quieras buscar: ");
        String palabra = sc.nextLine().trim().toLowerCase();
        var cont = 0;
        try(BufferedReader br = new BufferedReader(new FileReader (f))){
            String linea;
            while((linea= br.readLine())!= null){
                if(linea.trim().contains(palabra)){
                    System.out.println(linea);
                    cont++;
                }
            }
            System.out.println("En el fichero encontramos: " + cont +" veces la palabra: " + palabra);
        }catch (IOException  e){
            System.out.println("Hubo un error: " + e);
        }
    }
}
