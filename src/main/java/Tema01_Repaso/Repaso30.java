package Tema01_Repaso;

import java.io.File;
import java.util.Scanner;

//9.- Borra un archivo solo si el usuario confirma por consola (S/N). Usa delete() y valida
//resultado.
public class Repaso30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("indica la ruta del archivo que quieras borrar");
        File f = new File(sc.nextLine().trim());

        if(!f.exists()){
            System.out.println("su archivo no existe");
        }else{
            System.out.println("Quieres borrar el archivo: " + f.getName() + " (s/n)");
            String mensaje = sc.nextLine();
            if(!confirmar(mensaje)){
                System.out.println("De acuerno no borraremos el archivo: " + f.getName());
            }else{
                if(!f.delete()){
                    System.out.println("Hubo un error al borrar el archivo: " + f.getName());
                }else{
                    System.out.println("Se borro exitosamente");
                }
            }
        }
    }
    public static boolean confirmar(String mensaje){
        return mensaje.equals("s");
    }
}
