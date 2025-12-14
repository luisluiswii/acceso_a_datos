package Tema03_Xml;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio05 {

    static class Producto {
        String nombre;
        double precio;
        int stock;

        public Producto(String nombre, double precio, int stock) {
            this.nombre = nombre;
            this.precio = precio;
            this.stock = stock;
        }
    }

    public static void main(String[] args) {
        try {
            List<Producto> productos = new ArrayList<>();
            productos.add(new Producto("Teclado", 19.99, 15));
            productos.add(new Producto("Ratón", 9.99, 30));
            productos.add(new Producto("Monitor", 129.99, 10));
            productos.add(new Producto("Impresora", 89.50, 5));


            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.newDocument();

            Element tienda = doc.createElement("tienda");
            doc.appendChild(tienda);

            int id = 1;
            for (Producto p : productos) {
                Element producto = doc.createElement("producto");
                producto.setAttribute("id", String.valueOf(id++));

                Element nombre = doc.createElement("nombre");
                nombre.setTextContent(p.nombre);
                producto.appendChild(nombre);

                Element precio = doc.createElement("precio");
                precio.setTextContent(String.valueOf(p.precio));
                producto.appendChild(precio);

                Element stock = doc.createElement("stock");
                stock.setTextContent(String.valueOf(p.stock));
                producto.appendChild(stock);

                tienda.appendChild(producto);
            }

            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("carpeta_xml\\tienda.xml"));
            transformer.transform(source, result);

            System.out.println("XML creado correctamente: tienda.xml");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
