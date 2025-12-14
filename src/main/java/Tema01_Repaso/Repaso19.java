package Tema01_Repaso;

import java.io.File;
import java.util.Scanner;

//6. pide una ruta de directorio y lista sus archivos
// lista sus archivos
public class Repaso19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el directorio que quieras revisar");
        File f = new File(sc.nextLine().trim());
        if(!f.exists() || ! f.isDirectory()){
            System.out.println("El archivo no existe o no es directorio");
        }else{
            File [] lista  = f.listFiles();
            if (lista != null){
                for(File file : lista){
                    System.out.println("El nombre de su archivo es: " + file.getName());
                }
            }
        }

    }
}
