/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package archivosandroid;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/**
 *
 * @author 2DAM
 */
public class GestionarProyectoAndroid {

    Document doc;

    public Document abrirXMLDOM(File fichero) {
        Document resultado = null;
        this.doc = null;

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

            factory.setIgnoringComments(true);
            factory.setIgnoringElementContentWhitespace(true);

            DocumentBuilder builder = factory.newDocumentBuilder();
            resultado = builder.parse(fichero);
            this.doc = resultado; //Asignamos el documento(arbol) a la propiedad interna (al atributo)

            System.out.println("Abierto");
        } catch (IOException | ParserConfigurationException | SAXException e) {
            System.out.println(e.getMessage());
            this.doc = null;
        }
        return resultado;
    }

    public String mostrarIdYTitulo() {
        Node nodoProyecto = this.doc.getFirstChild();
        NodeList listaProyectos = nodoProyecto.getChildNodes();

        String salida = "";
        String[] datosAndroid;

        System.out.println("\n1. ID Y TITULO DE LOS PROYECTOS");

        for (int i = 0; i < listaProyectos.getLength(); i++) {

            Node nodoProyectos = listaProyectos.item(i);

            if (nodoProyectos.getNodeType() == Node.ELEMENT_NODE) {
                datosAndroid = procesarIdTitulo(nodoProyectos);
                salida = salida + "\nID del proyecto:" + datosAndroid[0];
                salida = salida + "\nTitulo del proyecto:" + datosAndroid[1];
                salida = salida + "\n-----------------------------------";
            }
        }
        return salida;
    }

    private String[] procesarIdTitulo(Node nodoProyecto) {
        String[] datos = new String[2]; //{, ,}

        datos[0] = "";
        datos[1] = "";

        //1. Atributo id
        Node atributo = nodoProyecto.getAttributes().getNamedItem("id");
        datos[0] = atributo.getNodeValue();

        //2. Recorrer ahora el titulo
        NodeList hijos = nodoProyecto.getChildNodes();
        for (int i = 0; i < hijos.getLength(); i++) {
            Node hijo = hijos.item(i);

            if (hijo.getNodeType() == Node.ELEMENT_NODE) {
                String nombre = hijo.getNodeName(); //dame el nombre del nodo
                if (nombre.equals("titulo")) {
                    datos[1] = hijo.getTextContent();
                }
            }
        }
        return datos;
    }

    /**
     * Proyecto hecho por el profesor donde usa un List
     *
     * @return List String
     */
    public List<String> listarIdYTitulo() {
        List<String> result = new ArrayList<>();

        //Acceder al elemento "proyecto"
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String id = p.getAttribute("id");
            String titulo = "";
            NodeList tnl = p.getElementsByTagName("titulo");
            if (tnl.getLength() > 0) {
                titulo = tnl.item(0).getTextContent().trim();
            }
            result.add(" * " + id + " - " + titulo);
        }
        return result;

    }

    private String contarPoryectos() {
        String salida = "";

        Node nodoProyecto = this.doc.getFirstChild();
        NodeList listaProyectos = nodoProyecto.getChildNodes();

        int total = listaProyectos.getLength();
        int entregados = 0;
        int noEntregados = 0;
        System.out.println("\n2. PROYECTOS ENTREGADOS");

        for (int i = 0; i < listaProyectos.getLength(); i++) {

            Node nodoProyectos = listaProyectos.item(i);

            if (nodoProyectos.getNodeType() == Node.ELEMENT_NODE) {
                String entregado = nodoProyectos.getAttributes().getNamedItem("entregado").getNodeValue();
                if (entregado.equals("true")) {
                    entregados++;
                } else {
                    noEntregados++;
                }
            }

            System.out.println("Total: " + total);
            System.out.println("Entregados: " + entregados);
            System.out.println("No entregados: " + noEntregados);
        }
        return salida;
    }

    public String cuentaProyectosYCompruebaEntregados() {
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        int total = proyectos.getLength();
        int entregadosTrue = 0;
        int entregadosFalse = 0;

        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String entregado = p.getAttribute("entregado");

            if (entregado != null) {
                if (entregado.equalsIgnoreCase("true")) {
                    entregadosTrue++;
                } else if (entregado.equalsIgnoreCase("false")) {
                    entregadosFalse++;
                } else {
                    entregadosFalse++;
                }
            } else {
                entregadosFalse++;
            }

        }
        return "- Total: " + total
                + "\n- Entregados a true: " + entregadosTrue
                + "\n- Entregados a false: " + entregadosFalse;
    }

    public List<String> nombreYEmailDe(String idProyecto) {
        List<String> result = new ArrayList<>();

        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);

            if (idProyecto.equalsIgnoreCase(p.getAttribute("id"))) {
                NodeList alumnos = p.getElementsByTagName("alumno");
                if (alumnos.getLength() > 0) {
                    Element alumno = (Element) alumnos.item(0);
                    String nombre = "";
                    String email = "";
                    NodeList nodoNombre = alumno.getElementsByTagName("nombre");
                    nombre = nodoNombre.item(0).getTextContent().trim();

                    NodeList nodoEmail = alumno.getElementsByTagName("email");
                    email = nodoEmail.item(0).getTextContent().trim();
                    result.add(nombre);
                    result.add(email);
                }
            }
        }
        return result;
    }

    public List<String> listarArchivosDe(String idProyecto) {
        List<String> listaDeArchivos = new ArrayList<>();
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            if (idProyecto.equals(p.getAttribute("id"))) {
                NodeList archivos = p.getElementsByTagName("archivo");
                for (int j = 0; j < archivos.getLength(); j++) {
                    listaDeArchivos.add(archivos.item(j).getTextContent().trim());
                }
            }
        }
        return listaDeArchivos;
    }

    public double notaMedia() {
        double resultado;
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        double sum = 0.0;
        double count = 0;

        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String notaStr = p.getAttribute("nota");
            if (!notaStr.isEmpty()) {
                double nota = Double.parseDouble(notaStr);
                sum = sum + nota;
                count = count + 1;
            }
        }

        return sum / count;
    }

    public List<String> proyectosConMasDeUn8() {
        List<String> salida = new ArrayList<>();
        NodeList proyectos = doc.getElementsByTagName("proyecto");

        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String notaStr = p.getAttribute("nota");
            if (!notaStr.isEmpty()) {
                double nota = Double.parseDouble(notaStr);
                String titulo = "";
                if (nota >= 8.0) {

                    NodeList titulos = p.getElementsByTagName("titulo");
                    titulo = titulos.item(0).getTextContent().trim();
                    salida.add(p.getAttribute("id") + " - " + titulo + " - " + nota);
                }

            }
        }
        return salida;
    }

    public List<String> filtradoKotlin() {
        List<String> salida = new ArrayList<>();
        NodeList proyectos = doc.getElementsByTagName("proyecto");

        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String lenguaje = p.getAttribute("lenguaje");

            if ("Kotlin".equalsIgnoreCase(lenguaje)) {
                String titulo = "";
                NodeList titulos = p.getElementsByTagName("titulo");

                if (titulos.getLength() > 0) {
                    titulo = titulos.item(0).getTextContent().trim();
                    salida.add(p.getAttribute("id") + " - " + titulo);
                }
            }
        }
        return salida;
    }

    public List<String> entregadosDespuesDe(LocalDate fechaEntrega) {
        List<String> salida = new ArrayList<>();
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            String entregado = p.getAttribute("entregado");
            boolean esEntregado = false;

            if (entregado.equalsIgnoreCase("true")) {
                esEntregado = true;
            }

            if (esEntregado) {
                NodeList listaFechas = p.getElementsByTagName("fechaEntrega");
                String fechaEntregaStr = listaFechas.item(0).getTextContent().trim();
                LocalDate fechaEntregaConvertida = LocalDate.parse(fechaEntregaStr);
                if (fechaEntregaConvertida.isAfter(fechaEntrega)) {
                    String titulo = "";
                    NodeList titulos = p.getElementsByTagName("titulo");
                    titulo = titulos.item(0).getTextContent().trim();
                    salida.add(p.getAttribute("id") + " - " + titulo + " - " + fechaEntregaStr);
                }

            }
        }
        return salida;
    }

    public List<String> titulosQueContienenSharePreferences() {
        List<String> salida = new ArrayList<>();
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            NodeList componentes = p.getElementsByTagName("componente");
            boolean usaShared = false;
            for (int j = 0; j < componentes.getLength(); j++) {
                String textoComponente = componentes.item(j).getTextContent();
                if (textoComponente.contains("SharedPreferences")) {
                    usaShared = true;
                }
            }
            if (usaShared) {
                NodeList titulos = p.getElementsByTagName("titulo");
                String titulo = titulos.item(0).getTextContent().trim();
                salida.add(p.getAttribute("id") + " - " + titulo);
            }

        }
        return salida;
    }

    public double aumentarNotaProyecto(String idProyecto, double incremento) {
        double resultado = 0;
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            if (idProyecto.equals(p.getAttribute("id"))) {
                String notaStr = p.getAttribute("nota");
                boolean tieneNota = false;
                double notaActual = 0.00;

                if (!notaStr.isEmpty()) {
                    notaActual = Double.parseDouble(notaStr);
                    tieneNota = true;

                }
                double nuevaNota = notaActual + incremento;
                if (nuevaNota > 10.0) {
                    nuevaNota = 10.0;
                }
                //Guardamos
                p.setAttribute("nota", Double.toString(nuevaNota));
                resultado = nuevaNota;
            }
        }
        return resultado;
    }

    public boolean anadirProyecto(String id, boolean entregado, String lenguaje,
            String nota, String nombreAlumno, String emailAlumno, String grupoAlumno,
            String titulo, String descripcion, String fechaEntrega,
            List<String> componentes, List<String> archivos) {
        Element raiz = doc.getDocumentElement();

        Element proyecto = doc.createElement("proyecto");
        proyecto.setAttribute("id", id);

        if (entregado) {
            proyecto.setAttribute("entregado", "true");
        } else {
            proyecto.setAttribute("entregado", "false");
        }

        proyecto.setAttribute("lenguaje", lenguaje);
        proyecto.setAttribute("nota", nota);

        Element alumno = doc.createElement("alumno");

        Element nombre = doc.createElement("nombre");
        nombre.setTextContent(nombreAlumno);

        Element email = doc.createElement("email");
        email.setTextContent(emailAlumno);

        Element grupo = doc.createElement("grupo");
        grupo.setTextContent(grupoAlumno);

        alumno.appendChild(nombre);
        alumno.appendChild(email);
        alumno.appendChild(grupo);

        proyecto.appendChild(alumno);

        Element tituloProyecto = doc.createElement("titulo");
        tituloProyecto.setTextContent(titulo);
        proyecto.appendChild(tituloProyecto);

        Element descProyecto = doc.createElement("descripcion");
        descProyecto.setTextContent(descripcion);
        proyecto.appendChild(descProyecto);

        Element fechaProyecto = doc.createElement("fechaEntrega");
        fechaProyecto.setTextContent(fechaEntrega);
        proyecto.appendChild(fechaProyecto);

        //para hacerlo mas simple no ponemos el atributo "tipo"
        //Para añadirlo seria mas facil un HashMap
        Element componentesElemento = doc.createElement("componentes");
        for (int i = 0; i < componentes.size(); i++) {
            Element comp = doc.createElement("componente");
            String texto = componentes.get(i);
            comp.setTextContent(texto);
            componentesElemento.appendChild(comp);
        }
        proyecto.appendChild(componentesElemento);

        Element archivosElemento = doc.createElement("meta:archivos");
        for (int i = 0; i < archivos.size(); i++) {
            Element arc = doc.createElement("archivos");
            String texto = archivos.get(i);
            arc.setTextContent(texto);
            archivosElemento.appendChild(arc);
        }
        proyecto.appendChild(archivosElemento);

        raiz.appendChild(proyecto);
        return true;
    }

    public boolean anadirArchivoAlProyecto(String idProyecto, String rutaArchivo) {
        boolean res = false;
        NodeList proyectos = doc.getElementsByTagName("proyecto");
        for (int i = 0; i < proyectos.getLength(); i++) {
            Element p = (Element) proyectos.item(i);
            if (idProyecto.equals(p.getAttribute("id"))) {
                //buscamos meta:archivos
                NodeList listaMeta = p.getElementsByTagName("meta:archivos");
                Element archivosElement = (Element) listaMeta.item(0);
                //o puedes hacer
                //Element archivosElement = (Element) p.getElementsByTagName("meta:archivos").item(0);

                Element nuevoArchivo = doc.createElement("archivo");
                nuevoArchivo.setTextContent(rutaArchivo);
                archivosElement.appendChild(nuevoArchivo);

                res = true;
            }
        }
        return res;
    }

    public boolean generarCSV(File destino) {
        boolean res = false;

        try {
            FileWriter fw = new FileWriter(destino, false);//false para que sobreescribe, true para que escriba al final

            //Escribimos la primera linea de cabecera (las columnas)
            fw.write("id, titulo, alumno, entregado, nota, fechaEntrega, lenguaje\n");

            //Obtener todos los proyectos
            NodeList proyectos = doc.getElementsByTagName("proyecto");
            //Ahora recorremos cada proyecto y extraemos lo que necesitamos
            for (int i = 0; i < proyectos.getLength(); i++) {
                Element p = (Element) proyectos.item(i);

                //Extreamos los atributos
                String id = p.getAttribute("id");
                String entregado = p.getAttribute("entregado");
                String nota = p.getAttribute("nota");
                String lenguaje = p.getAttribute("lenguaje");

                //Extraemos los elementos hijos
                String titulo = p.getElementsByTagName("titulo").item(0).getTextContent().trim();
                String fechaentrega = p.getElementsByTagName("fechaentrega").item(0).getTextContent().trim();

                //Extraermos el nombre del alumno para la columna alumno
                String alumno = p.getElementsByTagName("nombre").item(0).getTextContent().trim();

                //Empezamos a crear la fila del csv, separando comas y con un salto de linea
                String linea = id + "," + titulo + "," + alumno + "," + entregado + "," + nota + "," + fechaentrega + "," + lenguaje + "\n";

                //Escribimos la fila en el fichero csv
                fw.write(linea);
            }

            res = true;

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return res;
    }

    public boolean guardarDocumento(File destino) {
        boolean res = false;
        try {
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();

            //OutputKeys.METHOD Para el metodo del File
            transformer.setOutputProperty(OutputKeys.METHOD, "xml");
            //OutputKeys.ENCODING Para el tipo de codigo
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            //OutputKeys.INDENT Para salto de linea
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");

            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");

            DOMSource source = new DOMSource(this.doc);
            StreamResult sr = new StreamResult(destino);

            // Realizamos la transformación y se genera el xml
            transformer.transform(source, sr);

            res = true;
        } catch (TransformerException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return res;
    }

}
