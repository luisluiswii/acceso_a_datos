package Pruebas;

import javax.swing.*;

public class Prueba02 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Prueba");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize( 900,900);
        //Menu principal
        JMenuBar menuBar = new JMenuBar();
        JMenu menuSistema = new JMenu("Sistema");
        JMenu menuArchivos = new JMenu("Archivos");
        //Desplegables
        JMenuItem crearArchivos = new JMenuItem("Crea tu archivo");
        JMenuItem renombrarArchivos = new JMenuItem("Renombra tu archivo");
        JMenuItem apagarSistema = new JMenuItem("Apaga el sistema");
        JMenuItem suspenderSistema = new JMenuItem("Suspende el sistema");
        //Meter los desplegables en menu
        menuSistema.add(apagarSistema);
        menuSistema.add(suspenderSistema);
        menuArchivos.add(crearArchivos);
        menuArchivos.add(renombrarArchivos);
        menuBar.add(menuSistema);
        menuBar.add(menuArchivos);

        frame.setJMenuBar(menuBar);
        frame.setVisible(true);
    }
}
