package Tema01_ficheros;

//9.- Borra un archivo solo si el usuario confirma por consola (S/N). Usa delete() y valida
//resultado.

import java.io.File;
import java.util.Scanner;

public class Ejercicio09 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Escrive el archivo que quieras borrar");
        File f = new File(sc.nextLine().trim());
        if(!f.exists()){
            System.out.println("Hubo un error el archivo no existe");
        }else {
            System.out.println("Quieres borrar el archivo" + f.getName() + " borrar(s/n)");
            String respuesta = sc.nextLine().trim().toLowerCase();
            if(!confirmar(respuesta)){
                System.out.println("Operación cancelada por el usuario");
            }else{
                if (!f.delete()){
                    System.out.println("Hubo un error al borrar el archivo");
                }else{
                    System.out.println("El archivo fue borrado exitosamente");
                }
            }
        }


    }
    public static boolean confirmar(String entrada){
        entrada = entrada.trim().toLowerCase();
        return entrada.equals("s");
    }
}
