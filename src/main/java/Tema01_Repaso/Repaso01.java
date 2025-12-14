package Tema01_Repaso;

import java.io.File;
import java.util.Scanner;

//Dado un fichero muestra si se puede leer, escribir y ejecutar
//Metodos canRead, canWrite, canExecute

public class Repaso01 {

    public static void main(String[] args) {

        System.out.println("Escribe la ruta del fichero para saber si se puede escribir leer o ejecutar");
        Scanner sc = new Scanner(System.in);
        File f = new File(sc.nextLine().trim());

        if(!f.exists()){
            System.out.println("el fichero no existe");
        }else{
            System.out.println(f.canRead()?"el archivo se puede leer" : "el archivo no se puede leer");
            System.out.println(f.canWrite()?"el archivo se puede escribir" : "el archivo no se puede escribir");
            System.out.println(f.canExecute()?"el archivo se puede ejecutar" : "el archivo no se puede ejecutar");
        }

        sc.close();
    }

}
