package Tema01_Repaso;

import java.io.File;
import java.util.Scanner;

//Pide por consola una ruta y muestra si el fichero/directorio existe,
// si es archivo o carpeta, y su ruta absoluta
public class Repaso02 {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una ruta para saber si es fichero directorio, si existe y su ruta absoluta");
        File f = new File(sc.nextLine().trim());

        if(!f.exists()){
            System.out.println("La ruta no existe o no es válida.");
        }else{
            System.out.println(f.isDirectory()? "es directorio y su ruta absoluta es: "+ f.getAbsolutePath():"no es directorio y su ruta absoluta es: "+ f.getAbsolutePath());
            System.out.println(f.isFile()? "es archivo y su ruta absoluta es: "+ f.getAbsolutePath():"no es archivo y su ruta absoluta es: "+ f.getAbsolutePath());
        }
        sc.close();


    }
}
