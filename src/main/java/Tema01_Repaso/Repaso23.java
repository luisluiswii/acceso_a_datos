package Tema01_Repaso;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Scanner;

//7.- En un directorio, lista solo los ficheros
// con extensión .txt. (Usa listFiles(FilenameFilter)).
public class Repaso23 {
    public static void main(String[] args) {
        System.out.println("Dime la ruta del directorio que quieres para listar todos sus archivos .txt");
        Scanner sc = new Scanner(System.in);
        File f = new File(sc.nextLine().trim());

        if(!f.exists() || !f.isDirectory()){
            System.out.println("la ruta no existe o no es directorio");
        }else{
            FilenameFilter filtro = (d, nombre)->nombre.toLowerCase().endsWith(".txt");
            File [] list = f.listFiles(filtro);
            if(list == null){
                System.out.println("su lista esta vacía");
            }else{
                for(File file: list){
                    System.out.println(file.getName());
                }
            }
        }
    }
}
