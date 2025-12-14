package Tema01_ficheros;

import java.io.File;
import java.io.IOException;

//3.- Crea un fichero notas.txt en la carpeta proyecto (del ejercicio 2) con createNewFile();
//indica si ya existía.
public class Ejercicio03 {
    public static void main(String [] Args){
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\src");
        File nf = new File(f,"notas.txt");
        try {
            if (!f.exists()) {
                System.out.println("El directorio donde quiere crear el archivo no existe");
            } else if (!nf.exists()) {
                boolean creado = nf.createNewFile();
                if (!creado) {
                    System.out.println("Hubo un error al crear el archivo");
                } else {
                    System.out.println("Fue creado correctamente");
                }

            }
        }catch (IOException e){
            throw new RuntimeException();
        }
    }
}
