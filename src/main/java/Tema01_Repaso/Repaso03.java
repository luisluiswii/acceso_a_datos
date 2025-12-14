package Tema01_Repaso;

import java.io.File;

public class Repaso03 {

//Crea dentro del directorio actual la carpeta
// dam/accdat/ejercicios y muestra come se creó correctamente

    public static void main(String[] args){
        File ruta = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºCurso_dev\\acceso_a_datos");
        File f = new File(ruta,"proyecto/src/assets");

        if(!ruta.exists()){
            System.out.println("Lo siento tu ruta no existe");
        }else{
          boolean creado =  f.mkdirs();
            System.out.println(creado?"Los directorios fueron creados" : "Los directorios no fueros creados");

        }
    }

}
