package Tema01_Repaso;
//10.- Elimina recursivamente la carpeta proyecto creada en el ejercicio 2 (con todo su
//contenido).

import java.io.File;

public class Repaso18 {

    public  static void borrarArchivos(File f){
        if(!f.exists()){
            System.out.println("El directorio que quería borrar no existe");
        }else{
            File [] lista = f.listFiles();
            if(lista!= null) {
                for (File file : lista) {
                    borrarArchivos(file);
                }
            }
        }
        if (!f.delete()){
            System.out.println("Hubo un error al borrar el archivo");
        }else{
            System.out.println("El archivo se borro exitosamente");
        }
    }
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto");
        borrarArchivos(f);
    }
}
