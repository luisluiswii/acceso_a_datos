package Tema01_Repaso;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

//5.- Dado un fichero existente, muestra su tamaño (length()) y la última modificación
//(lastModified() formateada).
public class Repaso26 {
    public static void main(String[] args) {
        System.out.println("Dime la ruta que quieras saber su tamaño y su ultima fecha de actualización: ");
        Scanner sc = new Scanner(System.in);
        File f = new File(sc.nextLine().trim());

        if(!f.exists()){
            System.out.println("El archivo no existe");
        }else{
            Date d = new Date(f.lastModified());
            SimpleDateFormat forteo = new SimpleDateFormat("dd/MM/yyyy HH/mm/ss");
            String fechaEUW = forteo.format(d);

            System.out.println("Este es el tamaño de tu archivo: " + f.length());
            System.out.println("Esta el su ultima fecha de modificación: " + fechaEUW);
        }

    }
}
