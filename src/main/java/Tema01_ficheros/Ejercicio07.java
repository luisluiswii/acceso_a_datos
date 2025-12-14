package Tema01_ficheros;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Scanner;
//7.- En un directorio, lista solo los ficheros
// con extensión .txt. (Usa listFiles(FilenameFilter)).
public class Ejercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca la ruta del directorio: ");
        String path = sc.nextLine().trim();

        File dir = new File(path);
        if(!dir.exists() || !dir.isDirectory()){
            System.out.println("tonoto");
            return;
        }
        FilenameFilter soloTxt = (d, nombre)-> nombre.toLowerCase().endsWith(".txt");
        File [] files = dir.listFiles();
        if(files  == null){
            System.out.println("no se encontró contenido");
            return;

        }
        for (File file : files){
            System.out.println(file.getName());
        }
        sc.close();
    }
}
