package Pruebas;


import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ComoEscribir {
    public static void main(String[] args) {
        int numPersonas = 5;

        int[] edad = new int[numPersonas];
        String[] nombre = new String[numPersonas];
        String[] apellido = new String[numPersonas];

        try{
            FileWriter f = new FileWriter("ejerciocio1.txt");
            Scanner l = new Scanner(System.in);
            for(int i = 0; i < numPersonas; i++){
                System.out.print("\nDime el nombre del usuario" + (i + 1) + ": ");
                nombre[i] = l.nextLine();
                System.out.println("Dime el apellido del usuario" + (i + 1) + ": ");
                apellido[i] = l.nextLine();
                System.out.println("Dime la edad del usuario" + (i + 1) + ": ");
                edad[i] = l.nextInt();
                l.nextLine();

                f.write("\nUsuario " + (i + 1) + "\tNombre: " + nombre[i] + "\tApellido");

            }
        f.flush();
        l.close();
        }catch (IOException e){
            e.printStackTrace();
        }

    }


}
