package Tema01_Repaso;

import java.io.File;

//8.- Renombra notas.txt a notas_OLD.txt. Si no existe, muéstralo; si existe el destino,
//evítalo.
public class Repaso29 {
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\src\\notas.txt");
        File nf = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\src\\notas_OLD.txt");
        if(!f.exists()){
            System.out.println("El archivo no existe o ya fue modificado actualmente es: " + nf.getName() + f.getName());
        }else{
            if(!f.renameTo(nf)){
                System.out.println("no se pudo renombrar el archivo");
            }else{
                System.out.println("se pudo crear correctamente: " + nf.getName());
            }

        }
    }
}
