package Tema01_Repaso;

import com.sun.tools.javac.Main;

import java.io.File;
import java.util.Scanner;

//1.- Pide por consola una ruta y muestra si el fichero/directorio existe, si es archivo o
//carpeta, y su ruta absoluta.
public class Repaso06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la ruta para saber si es archivo o directorio");
        File f = new File(sc.nextLine().trim());
        if(!f.exists()){
            System.out.println("El archivo o directorio no existe");
        }else{
            System.out.println("El archivo o directorio existe");
            System.out.println( f.isFile() ? "es un archivo y su ruta absoluta es " + f.getAbsolutePath() : "no es un archivo y su ruta absoluta es" + f.getAbsolutePath() );
            System.out.println(f.isDirectory() ? "es directorio y su rutabsoluta es" + f.getAbsolutePath() : "no es directorio y su ruta absoluta es" + f.getAbsolutePath());
        }
    }

}
