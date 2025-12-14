package Tema01_Repaso;

import java.io.File;
import java.util.Scanner;

//6. pide una ruta de directorio y lista sus archivos
// lista sus archivos
public class Repaso22 {
    public static void main(String[] args) {
        System.out.println("indicame la ruta del directorio que quieras listar: ");
        Scanner sc = new Scanner(System.in);
        File  f = new File(sc.nextLine().trim());

        if(!f.exists() || !f.isDirectory()){
            System.out.println("el archivo no existe o no es directorio");
        }else{
            File [] list = f.listFiles();
            if(list == null){
                System.out.println("El directorio: " + f.getName() + " esta vacío");
            }else{
                for(File file: list){
                    System.out.println(file.getName());
                }
            }
        }
    }
}
