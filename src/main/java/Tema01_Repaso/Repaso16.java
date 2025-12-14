package Tema01_Repaso;

import java.io.File;

//8.- Renombra notas.txt a notas_OLD.txt. Si no existe, muéstralo; si existe el destino,
//evítalo.
public class Repaso16 {
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\src\\notas.txt");
        File nf = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\src\\notas_OLD.txt");

        if(!f.exists()){
            System.out.println("Hubo un error el archivo original no existe por lo tanto no lo podemos renombrar");
        }else{
            if(!nf.exists()){
                System.out.println("Actualmente no existe notas_OLD.txt, actualmente su nombre es: " + f.getName());
            boolean renombrado = f.renameTo(nf);
            if(!renombrado){
                System.out.println("Hubo un error al renombrar el archivo");
            }else{
                System.out.println("Renombramos el archivo exitosamente: " + nf.getName());
            }
            }else{
                System.out.println("Como existe notas_OLD.txt aquí se lo muestro: " + f.getName());
            }
        }


    }
}
