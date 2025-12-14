package Tema01_Repaso;

import java.io.File;
import java.io.IOException;

//3.- Crea un fichero notas.txt en la carpeta proyecto (del ejercicio 2) con createNewFile();
//indica si ya existía.
public class Repaso08 {
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto");
        File nf = new File(f,"notas.txt");
        try {
            if (!nf.createNewFile()) {
                System.out.println("Hubo un error al crear el archivo o ya existia");
            }else{
                System.out.println("El archivo fue creado correctamente");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
