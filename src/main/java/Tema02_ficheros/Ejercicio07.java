package Tema02_ficheros;

import java.io.*;
import java.sql.SQLOutput;
import java.util.Scanner;

//7.- Leer un archivo y mostrar solo las líneas que contengan una palabra
//Pide una palabra al usuario y muestra por consola solo las líneas del
// archivo texto.txt que la contengan (sin distinción de mayúsculas).
public class Ejercicio07 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        File f = new File("carpeta_ficheros\\texto.txt");
        System.out.println("Introduce la palabra que quieras buscar en el archivo: ");
        String palabra = sc.nextLine().trim().toLowerCase();
        int cont = 0;
        try(BufferedReader br = new BufferedReader(new FileReader(f))){
            String linea;
            while((linea =br.readLine())!=null){
                if(linea.toLowerCase().contains(palabra)){
                    System.out.println(linea);
                    cont++;
                }

            }
            System.out.println("Ten buenas tardes la palabra: "+ palabra +"fue introducida: " + cont +" veces");
        }catch (IOException iOe){
            System.out.println("Hubo un error" + iOe);
        }




    }
}
