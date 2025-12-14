package Tema01_Repaso;

import java.io.File;

//8.- Renombra notas.txt a notas_OLD.txt. Si no existe, muéstralo; si existe el destino,
//evítalo.
public class Repaso20 {
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\src\\notas.txt");
        File nf = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\proyecto\\src\\notas_OLD.txt");
        if(!f.exists()){
            System.out.println("Hubo un error el archivo no existe o ya fue modificado: " + nf.getName() );
        }else{
            boolean modificado = f.renameTo(nf);
            if (!modificado){
                System.out.println("Hubo un error al modificarlo: " + f.getName() );
            }else{
                System.out.println("Fue modificado exitosamente" + nf.getName());
            }
        }

    }
}
