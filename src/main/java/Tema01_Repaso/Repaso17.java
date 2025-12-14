package Tema01_Repaso;

import java.io.File;
import java.text.DateFormat;
import java.util.Date;
import java.util.Scanner;

////5.- Dado un fichero existente, muestra su tamaño (length()) y la última modificación
////(lastModified() formateada).
public class Repaso17 {
    public static void main(String[] args) {
        System.out.println("Digame la ruta del fichero que desé para saber su tamaño y su ultima fecha de modificación: ");
        Scanner sc = new Scanner(System.in);
        File f = new File(sc.nextLine().trim());

        if(!f.exists()){
            System.out.println("El fichero que quería seleccionar no existe");
        }else{
            Date d = new Date(f.lastModified());
            String fechaFormateada = DateFormat.getDateInstance().format(d);
            System.out.println("El tamaño del fichero es: " + f.length() +" bytes y su ultima fecha de modificación fue: " + fechaFormateada);
        }

    }
}
