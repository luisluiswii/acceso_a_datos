package Tema01_Repaso;

import java.io.File;
import java.util.Scanner;

//Dado un fichero, muestra si se puede leer,
// escribir y ejecutar (métodos canRead(), canWrite(), canExecute()).
public class Repaso05 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la ruta de un fichero para saber si se puede leer, escribir o ejecutar");
        File f  = new File(sc.nextLine());

        if(!f.exists()){
            System.out.println("el archivo no existe o la ruta es invalida");
        }else{
            System.out.println(f.canRead()?"se puede leer":"no se puede leer");
            System.out.println(f.canWrite()?"se puede escribir":" no se puede escribir");
            System.out.println(f.canExecute()?"se puede ejecutar " : "no se puede ejecutar");
        }
        sc.close();
    }
}
