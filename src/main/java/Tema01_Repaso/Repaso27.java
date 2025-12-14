package Tema01_Repaso;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Scanner;

//7.- En un directorio, lista solo los ficheros
// con extensión .txt. (Usa listFiles(FilenameFilter)).
public class Repaso27 {
    public static void main(String[] args) {
        System.out.println("Dime el directorio que quieras revisar todos sus ficheros");
        Scanner sc = new Scanner(System.in);
        File f = new File(sc.nextLine().trim());

        if(!f.exists() || !f.isDirectory()){
            System.out.println("Hubo un error: o no existe o no es directorio");

        }else{
            FilenameFilter soloTxt = (d, filtro) -> filtro.toLowerCase().endsWith(".txt");
            File [] list = f.listFiles(soloTxt);
            if (list != null){
                for(File file : list){
                    System.out.println(file.getName());
                }

            }else{
                System.out.println("no se encontró contenido en el directorio");
            }

        }
    }
}
