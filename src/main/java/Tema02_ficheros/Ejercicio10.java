package Tema02_ficheros;

import java.io.*;

//10.- Exportar un listado con formato tabular
//Crea un programa que escriba un archivo 'empleados.txt' con los siguientes datos tabulados:
//Nombre     Puesto         Salario
//Ana       Programadora    2000
//Luis      Administrador   1800
//Marta     Diseñadora      1950
public class Ejercicio10 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\empleados.txt");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
            bw.write(String.format("%-10s %-15s %-10s", "Nombre", "Puesto", "Salario"));
            bw.newLine();
            bw.write(String.format("%-10s %-15s %-10d", "Ana", "Programadora", 2000));
            bw.newLine();
            bw.write(String.format("%-10s %-15s %-10d", "Luis", "Administrador", 1800));
            bw.newLine();
            bw.write(String.format("%-10s %-15s %-10d", "Marta", "Diseñadora", 1950));
            bw.newLine();
            System.out.println("Ficha de empleados creados correctamente");
        }catch (IOException e){
            System.out.println("Hubo un error: " + e);
        }
    }
}
