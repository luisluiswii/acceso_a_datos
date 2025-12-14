package Tema01_Repaso;

import java.io.File;
import java.util.Scanner;

//9.- Borra un archivo solo si el usuario confirma por consola (S/N). Usa delete() y valida
//resultado.
public class Repaso24 {
    public static void main(String[] args) {
        System.out.println("Dime la ruta del archivo que quieras borrar: ");
        Scanner sc = new Scanner(System.in);
        File f = new File(sc.nextLine());
        if (!f.exists() ){
            System.out.println(" El archivo no existe ");
        }else{
            System.out.println("Estas seguro que quieres borrar: " + f.getName() + " (s/n)");
            String borrar = sc.nextLine().trim().toLowerCase();
            if (!confirmar(borrar)){
                System.out.println("El archivo no sera borrado");
            }else {
                if (f.delete()){
                    System.out.println("Archivo borrado exitosamente");
                }else{
                System.out.println("hubo un error al borrado");
                }
            }
        }
    }
    public static boolean confirmar(String borrar){
        return borrar.equals("s");

    }
}
