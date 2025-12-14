package Tema01_Repaso;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Scanner;

//7.- En un directorio, lista solo los ficheros
// con extensión .txt. (Usa listFiles(FilenameFilter)).
public class Repaso31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el directorio que quieras revisar para listar los ficheros .txt");
        File f = new File(sc.nextLine().trim());

        if(!f.exists() || !f.isDirectory()){
            System.out.println("Esta ruta no existe o no es directorio");
        }else{
            FilenameFilter soloTxt = (d,filtro)-> filtro.toLowerCase().endsWith(".txt");
            File [] list = f.listFiles(soloTxt);
            if(list == null){
                System.out.println("Su directorio esta vacío");
            }else{
                for(File file : list){
                    System.out.println("nombre: " + file.getName());
                }
            }
        }
    }
}
