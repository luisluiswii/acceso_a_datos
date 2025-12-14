package Pruebas;

import java.io.FileReader;
import java.io.IOException;

public class ComoLeer {
    public static void main(String[] args) {
        try(FileReader reader = new FileReader("datos.txt")){
            int c = reader.read();
            while (c != -1){
                System.out.print((char) c);
                c = reader.read();
            }
            reader.close();
        }catch (IOException e){
            System.out.println("Error" + e.getMessage());
        }

    }
}
