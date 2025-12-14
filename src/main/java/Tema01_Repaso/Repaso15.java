package Tema01_Repaso;

import java.io.File;

//10.- Elimina recursivamente la carpeta proyecto creada en el ejercicio 2 (con todo su
//contenido).
public class Repaso15 {
    public static void borrarArchivo(File f){
        if(!f.exists()){
            System.out.println("como el archivo no existía no se pudo borrar");
        return;
        }
        if(!f.isDirectory()){
            System.out.println("Hubo un error no podemos borrar el documento debido a que no es un dierectorio");
        }else{
            File [] lista = f.listFiles();
            if (lista != null){
                for(File file : lista){
                    borrarArchivo(file);
                }
            }
        }
        if(f.delete()){
            System.out.println("el archivo se pudo borrar exitosamente");
        }else{
            System.out.println("Hubo un error el archivo no se pudo borrar");
        }
    }
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto");
        borrarArchivo(f);


    }
}
