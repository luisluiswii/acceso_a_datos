package Tema01_Repaso;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Scanner;

//7.- En un directorio, lista solo los ficheros
// con extensión .txt. (Usa listFiles(FilenameFilter)).
public class Repaso12 {

    public static void main(String[] args) {
        String soloTxt= ".txt";
        Scanner sc = new Scanner(System.in);
        System.out.println(" Dime el  directorio que quieres revisar los ficheros con extension txt ");
        File f = new File(sc.nextLine().trim());
        if(!f.exists()){
            System.out.println("tu archivo no existe");
        } else if (!f.isDirectory()) {
            System.out.println("lo siento pero tu archivo existe pero no es directorio");
        }else{
            FilenameFilter filtro = new FilenameFilter() {
                @Override
                public boolean accept(File dir, String name) {
                    return name.endsWith(".txt");
                }
            };
            File [] lista = f.listFiles(filtro);
            for(File file : lista){
                System.out.println("archivos txt:" + file.getName());
            }
        }
    }
}
