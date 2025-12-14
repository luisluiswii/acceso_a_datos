package Tema01_Repaso;

import java.io.File;
import java.util.Scanner;

//6. pide una ruta de directorio y lista sus archivos
// lista sus archivos
public class Repaso28 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la ruta del directorio que quieras listar: ");
        File f = new File(sc.nextLine().trim());

        if (!f.exists() || !f.isDirectory()){
            System.out.println("No existe o no es directorio");
        }else{
            File [] list = f.listFiles();
            if (list == null){
                System.out.println("no hay archivos dentro de su directorio");
            }else{
                for(File file : list){
                    System.out.println(file.getName());
                }

            }
        }
    }
}
