package Pruebas;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class LeerConScanner {
    public static void main(String[] args) {
        try{
            File f= new File("fileName.txt");
            Scanner sc = new Scanner(f);
            while(sc.hasNextLine()){
                String d = sc.nextLine();
                System.out.println(d);
            }
        sc.close();
        }catch (IOException e){
            System.out.println("Hubo un error: " + e);

        }
    }
}
