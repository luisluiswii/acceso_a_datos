package Tema01_ficheros;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
//5.- Dado un fichero existente, muestra su tamaño (length()) y la última modificación
//(lastModified() formateada).
public class Ejercicio05 {
    public static void main(String []Args) {

        Scanner sc = new Scanner(System.in);
        System.out.println(" Dime como es la ruta del archivo que quieres resvisar: ");
        File f = new File(sc.nextLine().trim());
        if(!f.exists()){
            System.out.println("Lo siento hubo un error este archivo no existe ");
        }else{
                Date utimaFechaModificacion = new Date(f.lastModified());
                SimpleDateFormat formatoEuropeo = new SimpleDateFormat("dd/MM/yyyy HH:mm");
                String fechaFormateada = formatoEuropeo.format(utimaFechaModificacion);

                System.out.println("El tamaño en bytes del archivo es: " + f.length());
                System.out.println(("La ultima fecha de modificación fue: " + fechaFormateada));

        }


    }
}
