package Tema01_Repaso;

import java.io.File;
import java.util.Scanner;

//6.- Pide una ruta de directorio y lista sus archivos y subdirectorios (nombre, si es
//dir/archivo, tamaño si aplica).
public class Repaso11 {
    public static void main(String[] args) {
        System.out.println("Dime la la ruta del directorio que quieres listar");
        Scanner sc = new Scanner(System.in);
        File f = new File(sc.nextLine().trim());
        File[] lista = f.listFiles();
        for(File file : lista){
            System.out.println("Nombre del archivo: " + file.getName());
            System.out.println(file.isDirectory()? "es directorio" : "no es directorio");
            System.out.println((file.isFile()? "es archivo" : " no es archivo"));
            System.out.println("Su tamaño es de " + file.length());
        }
    }
}
