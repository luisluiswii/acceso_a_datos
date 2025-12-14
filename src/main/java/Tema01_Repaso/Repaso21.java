package Tema01_Repaso;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Scanner;

//7.- En un directorio, lista solo los ficheros
// con extensión .txt. (Usa listFiles(FilenameFilter)).
public class Repaso21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la rucha de el directorio que quieras revisar");
        File f = new File(sc.nextLine().trim());

        if(!f.exists() && !f.isDirectory()){
            System.out.println("Hubo un error tu ruta no existe o no es directorio");
        }else{
            FilenameFilter soloTxt = (d, nombre)-> nombre.toLowerCase().endsWith(".txt");
            File [] lista = f.listFiles(soloTxt);
            if(lista == null) {
                System.out.println("no tiene contenido el directorio");
            }else {
                for (File file : lista) {
                    System.out.println(file.getName());
                }
                sc.close();
            }
        }
    }
}
