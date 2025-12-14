package Tema01_ficheros;

import java.io.File;
import java.util.Scanner;

//Dado un fichero muestra si se puede leer, escribir y ejercutar
public class Ejercicio04 {
    public static void main(String []Args){
        Scanner sc = new  Scanner(System.in);
        System.out.println("Dime como es la ruta del archivo que quieres resvisar: ");
        File f = new File (sc.nextLine().trim());
        if(!f.exists()){
            System.out.println(" Hubo un error el archivo no existe");
        }else{
            System.out.println(f.canRead()? "El archivo se puede leer" : "el archivo no se puede leer");
            System.out.println(f.canWrite()?"El archivo se puede escribir " : "el archivo no se puede escribir");
            System.out.println(f.canExecute()? "El archivo se puede ejecutar": " el archivo no se puede ejecutar");
        }


    }
}
