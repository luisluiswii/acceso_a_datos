package Tema03_Xml;

import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

/*
4. Crear un XML desde cero

Tarea:

Crear con DOM un nuevo documento XML que tenga esta estructura:
<empresa>

   <departamento0 nombre="Informática">

       <empleado>

           <nombre>Ana</nombre>

           <puesto>Desarrolladora</puesto>

       </empleado>

   </departamento>

</empresa>

Guardar el documento como empresa.xml.
 */
public class Ejercicio04 {
    public static void main(String[] args) {

        try {

            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.newDocument();

            Element eRaiz = doc.createElement("empresa");
            doc.appendChild(eRaiz);

            Element departamento = doc.createElement("departamento");
            eRaiz.appendChild(departamento);

            Attr attr = doc.createAttribute("nombre");
            attr.setValue("Informática");
            departamento.setAttributeNode(attr);

            Element empleado = doc.createElement("empleado");
            departamento.appendChild(empleado);

            Element nombre = doc.createElement("nombre");
            nombre.setTextContent("Ana");
            empleado.appendChild(nombre);

            Element puesto = doc.createElement("puesto");
            puesto.setTextContent("Desarrolladora");
            empleado.appendChild(puesto);


            // Clases necesarias para la creación del archivo XML a partir de la estructura DOM creada
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("carpeta_xml\\empresa.xml"));

            transformer.transform(source, result);

            System.out.println("Fin de programa -> Se ha creado del fichero XML");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }
}
