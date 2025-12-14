package Pruebas;

import java.util.Scanner;

public class Prueba01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner("10 20 30");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println(a+b+c);
        sc.close();
    }
}
