package Tema01_ficheros;

import java.io.File;
//2.- Crea dentro del directorio actual la carpeta proyecto/src/assets, usando mkdirs() y
//muestra si se creó correctamente.
public class Ejercicio02 {
    public static void main(String [] Args){
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos");
        File nf = new File(f, "proyecto/src/assets");

        if(!f.exists()){
            System.out.println("Lo sentimos la ruta donde quiere crear su directorio no existe");
        }else{
            boolean creado = nf.mkdirs();
            if(creado){
                System.out.println("El comando fue creado");
            }else{
                System.out.println("Hubo un error al crearlo o ya estaba creado");
            }
        }

    }
}
