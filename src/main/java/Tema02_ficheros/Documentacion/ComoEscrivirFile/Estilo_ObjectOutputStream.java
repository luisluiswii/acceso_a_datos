package Tema02_ficheros.Documentacion.ComoEscrivirFile;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/*
    Clase: ObjectOutputStream
    ------------------------------------------------------------------------------------------------------------
    ¿QUÉ ES?
    - Clase que permite guardar objetos completos en un archivo en formato binario.
    - Se usa junto con ObjectInputStream para leerlos después.
    - El objeto debe implementar la interfaz Serializable.

    ¿CÓMO FUNCIONA?
    - Se crea un ObjectOutputStream asociado a un FileOutputStream.
    - Se usa el método0 writeObject() para guardar el objeto.
    - El archivo resultante no es legible como texto.

    VENTAJAS:
    - Permite guardar estructuras completas (objetos, listas, etc.).
    - Muy útil para persistencia de datos entre ejecuciones.

    DESVENTAJAS:
    - El objeto debe ser Serializable.
    - No es compatible entre versiones si la clase cambia.
    ------------------------------------------------------------------------------------------------------------
*/

// Clase de ejemplo que implementa Serializable
class Persona implements Serializable {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
}

public class Estilo_ObjectOutputStream {
    public static void main(String[] args) {
        // Creamos un objeto que queremos guardar
        Persona p = new Persona("Jose", 32);

        // try-with-resources: asegura que el archivo se cierre automáticamente al finalizar
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("archivo7.obj"))) {

            // Escribimos el objeto en el archivo
            oos.writeObject(p);

        } catch (IOException e) {
            // Captura y muestra cualquier error de entrada/salida
            System.out.println("Error: " + e.getMessage());
        }
    }
}
