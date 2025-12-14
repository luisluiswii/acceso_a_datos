package Tema01_Repaso;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

//5.- Dado un fichero existente, muestra su tamaño (length()) y la última modificación
//(lastModified() formateada).
public class Repaso25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la ruta del archivo que quieres saber su tamaño y fecha");
        File f = new File(sc.nextLine().trim());
        if(!f.exists()){
            System.out.println("El archivo no existe");
        }else{
            Date d = new Date(f.lastModified());
            SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            String formateado = format.format(d);
            System.out.println("El tamaño del archivo es: " + f.length() +" y su fecha de su ultimo formateo: " + formateado);

        }


    }
}
