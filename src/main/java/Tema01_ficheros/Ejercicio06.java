package Tema01_ficheros;

//6. pide una ruta de directorio y lista sus archivos
// lista sus archivos
import java.io.File;
import java.util.Scanner;

public class Ejercicio06 {
    public static void main(String[] Args) {
        System.out.println("dame la ruta de directorio para listar sus archivos y subdirectorios");
        Scanner sc = new Scanner(System.in);
        File f = new File(sc.nextLine().trim());

        if (!f.isDirectory() || !f.exists()) {
            System.out.println("Perdone esto no es un directorio o no existe");
            sc.close();
        } else {
            File[] archivos = f.listFiles();
            if(archivos != null) {
                for (File file : archivos) {
                    String tipo = file.isDirectory() ? "es directorio" : "es un archivo";
                    String tam = file.isFile() ? "como es archivo este es su tamaño: " + file.length() : "como es un directorio no tiene tamaño";
                    System.out.println("nombre: " + file.getName());
                    System.out.println(tipo);
                    System.out.println(tam);
                }
            }else{
                System.out.println("El directorio esta vacío");
            }


        }
    }
}