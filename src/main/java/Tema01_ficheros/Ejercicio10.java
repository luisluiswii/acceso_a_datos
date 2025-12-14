package Tema01_ficheros;

import java.io.File;

//10.- Elimina recursivamente la carpeta proyecto creada en el ejercicio 2 (con todo0 su
//contenido).
public class Ejercicio10 {
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto");
        borradoArchivos(f);
    }
    public static void borradoArchivos(File f){
        if(!f.exists()){
            System.out.println("Hubo un error su directorio no existe");
        }else{
            File [] lista = f.listFiles();
            if (lista != null){
                for(File file : lista){
                    borradoArchivos(file);
                }
            }
        }
        if (!f.delete()){
            System.out.println("Hubo un error al borrar el archivo");
        }else{
            System.out.println("El archivo fue borrado exitosamente");
        }
    }
}
