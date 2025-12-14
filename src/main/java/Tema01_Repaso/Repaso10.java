package Tema01_Repaso;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

//5.- Dado un fichero existente, muestra su tamaño (length()) y la última modificación
//(lastModified() formateada).
public class Repaso10 {
    public static void main(String[] args) {
        System.out.println("Digame el fichero que quiera saber su tamaño y fecha de modificación");
        Scanner sc = new Scanner(System.in);
        File f = new File(sc.nextLine().trim());
        if(!f.exists()){
            System.out.println("Hubo un error el fichero no existe");
        }else{
            System.out.println("el tamaño del fichero es: " + f.length());
            Date fechaModificacion = new Date(f.lastModified());
            SimpleDateFormat formatoEuropeo = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            String fechaFormateada = formatoEuropeo.format(fechaModificacion);

            System.out.println("la ultima modificación del archivo fue: " + fechaFormateada);
        }
    }
    }
