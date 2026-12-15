package gestorincidenciasdom;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/**
 *
 * @author alvis
 */
public class GestionarIncidencias {

    Document doc;

    public Document abrirXMLDOM(File fichero) {
        this.doc = null; //va a ser nuestro árbol DOM
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

            factory.setIgnoringComments(true);
            factory.setIgnoringElementContentWhitespace(true);

            DocumentBuilder builder = factory.newDocumentBuilder();

            this.doc = builder.parse(fichero);
            System.out.println("Abierto");

        } catch (IOException | ParserConfigurationException | SAXException e) {
            System.out.println(e.getMessage());
        }
        return this.doc;
    }

    public List<String> listarIdYTitulo() {
        List<String> salida = new ArrayList();
        NodeList lista = doc.getElementsByTagName("incidencia");

        for (int i = 0; i < lista.getLength(); i++) {
            Element p = (Element) lista.item(i);
            String id = p.getAttribute("id");

            NodeList titulos = p.getElementsByTagName("titulo");
            String titulo = "";
            if (titulos.getLength() > 0) {
                titulo = titulos.item(0).getTextContent().trim();
            }
            salida.add(id + "-" + titulo);
        }

        return salida;
    }

    public List<String> contarResumenEstado() {
        List<String> salida = new ArrayList<>();
        Node nodesIncidencia = this.doc.getFirstChild();
        NodeList lista = nodesIncidencia.getChildNodes();

        int total = lista.getLength();
        int resuelto = 0;
        int noResuelto = 0;
        for (int i = 0; i < lista.getLength(); i++) {
            Node nodeIncidencia = lista.item(i);

            if (nodeIncidencia.getNodeType() == Node.ELEMENT_NODE) {
                String resulta = nodeIncidencia.getAttributes().getNamedItem("resuelta").getNodeValue();

                if (resulta.equals("true")) {
                    resuelto++;
                } else if (resulta.equals("false")) {
                    noResuelto++;
                }
            }
        }
        salida.add("Total: " + total + "| Resueltas: " + resuelto + "| Pendientes: " + noResuelto);

        return salida;
    }

    public String obtenerDatosReportante(String id) {
        String salida = "";
        NodeList lista = doc.getElementsByTagName("incidencia");

        for (int i = 0; i < lista.getLength(); i++) {

            Element p = (Element) lista.item(i);

            if (id.equalsIgnoreCase(p.getAttribute("id"))) {
                NodeList reportantes = p.getElementsByTagName("reportante");
                if (reportantes.getLength() > 0) {
                    Element reportante = (Element) reportantes.item(0);

                    String nombre = "";
                    NodeList nom = reportante.getElementsByTagName("nombre");
                    nombre = nom.item(0).getTextContent().trim();

                    String email = "";
                    NodeList ema = reportante.getElementsByTagName("email");
                    email = ema.item(0).getTextContent().trim();

                    salida = nombre + "(" + email + ")";
                } else {
                    salida = "Incidencia no encontrada";
                }
            }

        }

        return salida;
    }

    public List<String> listarEtiquetasMeta(String id) {
        List<String> salida = new ArrayList<>();
        NodeList lista = doc.getElementsByTagName("incidencia");
        for (int i = 0; i < lista.getLength(); i++) {

            Element p = (Element) lista.item(i);

            if (id.equalsIgnoreCase(p.getAttribute("id"))) {
                NodeList metas = p.getElementsByTagName("meta:etiquetas");

                for (int j = 0; j < metas.getLength(); j++) {

                    salida.add(metas.item(j).getTextContent().trim());
                }
            }

        }
        return salida;
    }

    public double calcularMediaSeveridad() {
        double salida;
        NodeList lista = doc.getElementsByTagName("incidencia");

        double suma = 0.0;
        double total = 0.0;
        for (int i = 0; i < lista.getLength(); i++) {
            Node nodeSeveridad = lista.item(i);

            if (nodeSeveridad.getNodeType() == Node.ELEMENT_NODE) {
                String severidad = nodeSeveridad.getAttributes().getNamedItem("severidad").getNodeValue();

                if (!severidad.isEmpty()) {
                    Double numSeve = Double.parseDouble(severidad);
                    suma += numSeve;
                    total++;
                }
            }
        }
        salida = suma / total;
        return salida;
    }

    public List<String> listarPorSeveridadMinima(double umbral) {
        List<String> salida = new ArrayList();
        NodeList lista = doc.getElementsByTagName("incidencia");

        for (int i = 0; i < lista.getLength(); i++) {
            Element p = (Element) lista.item(i);
            String severidad = p.getAttribute("severidad");

            if (!severidad.isEmpty()) {
                double seve = Double.parseDouble(severidad);
                if (seve >= 8) {
                    NodeList titulos = p.getElementsByTagName("titulo");
                    String titulo = "";
                    if (titulos.getLength() > 0) {
                        titulo = titulos.item(0).getTextContent().trim();
                    }
                    salida.add(p.getAttribute("id") + "-" + titulo + "-" + severidad);
                }
            }

        }

        return salida;
    }

    public List<String> filtarPorTipo(String tipoBuscado) {
        List<String> salida = new ArrayList();
        NodeList lista = doc.getElementsByTagName("incidencia");

        for (int i = 0; i < lista.getLength(); i++) {
            Element p = (Element) lista.item(i);
            String tipo = p.getAttribute("tipo");

            if (tipo.equalsIgnoreCase(tipoBuscado)) {
                NodeList titulos = p.getElementsByTagName("titulo");
                String titulo = "";
                if (titulos.getLength() > 0) {
                    titulo = titulos.item(0).getTextContent().trim();
                }
                salida.add(p.getAttribute("id") + "-" + titulo);
            }
        }
        return salida;
    }
}
