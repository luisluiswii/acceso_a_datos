package Tema01_Repaso;

import java.io.File;

//8.- Renombra notas.txt a notas_OLD.txt. Si no existe, muéstralo; si existe el destino,
//evítalo.
public class Repaso13 {
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\notas.txt");
        File nf = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\notas_OLD.txt");
        if(!f.exists()){
            System.out.println("Hubo un error y no existe el archivo");

        }else if(f.renameTo(nf)){
            System.out.println("Se renombro exitosamente: "+ f.getName());
        }else{
            System.out.println("No se pudo renombrar: "+f.getName());
        }
    }

}
