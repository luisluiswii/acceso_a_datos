package Tema01_Repaso;

import java.io.File;
import java.util.Scanner;

//4.- Dado un fichero, muestra si se puede leer, escribir y ejecutar (métodos
//canRead/canWrite/canExecute).
public class Repaso09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Indicame la ruta que quiera revisar: ");
        File f = new File(sc.nextLine().trim());
        if(!f.exists()){
            System.out.println("Hubo un error no existe el fichero");
        }else{
            System.out.println(f.canRead()? "el archivo se puede leer" : "hubo un error no se puede leer");
            System.out.println(f.canWrite()? "el archivo se puede escribir" : "hubo un error no se puede escribir");
            System.out.println(f.canExecute()? "el archivo se puede ejecutar": "hubo un error el archivo no se puede ejecutar");
        }
    }
}
