package Tema01_Repaso;


//Crea un fichero notas.txt en la carpeta proyecto
// (del ejercicio 2) con createNewFile(); indica si ya existía.

import java.io.File;
import java.io.IOException;
//Crea un fichero notas.txt en la carpeta ejercicios (del ejercicio2) e indica si ya exisstia

public class Repaso04 {
    public static void main(String []args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\notas.txt");
        try {

            if (!f.exists()) {
                boolean creado = f.createNewFile();
                if(creado){
                    System.out.println(" el archivo fue creado");
                }else{
                    System.out.println(" no se pudo crear el archivo");
                }
            }else{
                System.out.println("el archivo ya existía");
            }
        }catch (IOException e){
            System.out.println("hubo un error al crear el nuevo archivo");
        }
    }
}
