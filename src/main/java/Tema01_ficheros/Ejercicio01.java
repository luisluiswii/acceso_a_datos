package Tema01_ficheros;

import java.io.File;
import java.util.Scanner;
//1.- Pide por consola una ruta y muestra si el fichero/directorio existe, si es archivo o
//carpeta, y su ruta absoluta.
public class Ejercicio01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la ruta del archivo:");
        String entradaTeclado = sc.nextLine().trim();
        File f = new File(entradaTeclado);
        sc.close();
        if(!f.exists()){
            System.out.println("Hubo un error el archivo no existe");
        }else{
            System.out.println("Ruta absoluta: " + f.getAbsolutePath() + (f.isFile()? "\nEs archivo" : "no es archivo"));
            System.out.println("Ruta absoluta: " + f.getAbsolutePath() + (f.isDirectory()? "\nEs directorio" : "no es directorio"));
        }
    }
}