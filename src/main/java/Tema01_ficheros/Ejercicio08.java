package Tema01_ficheros;

import java.io.File;

//8.- Renombra notas.txt a notas_OLD.txt. Si no existe, muéstralo; si existe el destino,
//evítalo.
public class Ejercicio08 {
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\src\\notas.txt");
        File nf = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\src\\notas_OLD.txt");
        if(!f.exists()){
            System.out.println("Hubo un error su destino no existe o ya fue renombrado: " + nf.getName());
        }else {
            boolean renombrado = f.renameTo(nf);
            if(!renombrado){
                System.out.println("Hubo un error al renombrar el archivo o ya fue renombrado" +f.getName());
            }else{
                System.out.println("Fue renombrado exitosamente: " + nf.getName() );
            }

        }
    }
}
