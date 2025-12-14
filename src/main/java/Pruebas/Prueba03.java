package Pruebas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Prueba03 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Formulario de prueba");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 300);
        frame.setLayout(new BorderLayout());

        // Barra de menú
        JMenuBar menuBar = new JMenuBar();
        JMenu menuSistema = new JMenu("Sistema");
        JMenu menuArchivos = new JMenu("Archivos");
        menuSistema.add(new JMenuItem("Apaga el sistema"));
        menuSistema.add(new JMenuItem("Suspende el sistema"));
        menuArchivos.add(new JMenuItem("Crea tu archivo"));
        menuArchivos.add(new JMenuItem("Renombra tu archivo"));
        menuBar.add(menuSistema);
        menuBar.add(menuArchivos);
        frame.setJMenuBar(menuBar);

        // Panel del formulario
        JPanel formulario = new JPanel(new GridLayout(4, 2, 10, 10));
        formulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Campos del formulario
        JLabel labelNombre = new JLabel("Nombre:");
        JTextField campoNombre = new JTextField();

        JLabel labelCorreo = new JLabel("Correo electrónico:");
        JTextField campoCorreo = new JTextField();

        JLabel labelEdad = new JLabel("Edad:");
        JTextField campoEdad = new JTextField();

        JButton botonEnviar = new JButton("Enviar");

        // Añadir componentes al panel
        formulario.add(labelNombre);
        formulario.add(campoNombre);
        formulario.add(labelCorreo);
        formulario.add(campoCorreo);
        formulario.add(labelEdad);
        formulario.add(campoEdad);
        formulario.add(new JLabel("")); // espacio vacío
        formulario.add(botonEnviar);

        // Lógica del botón
        botonEnviar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = campoNombre.getText().trim();
                String correo = campoCorreo.getText().trim();
                String edad = campoEdad.getText().trim();

                if (nombre.isEmpty() || correo.isEmpty() || edad.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Por favor, rellena todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    String mensaje = "Nombre: " + nombre + "\nCorreo: " + correo + "\nEdad: " + edad;
                    JOptionPane.showMessageDialog(frame, mensaje, "Datos introducidos", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        // Añadir el formulario al frame
        frame.add(formulario, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
