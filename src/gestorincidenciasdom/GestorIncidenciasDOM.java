/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestorincidenciasdom;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alvis
 */
public class GestorIncidenciasDOM {

    public static void main(String[] args) {

        try {
            File archivo = new File("incidencias.xml");
            GestionarIncidencias gestionar = new GestionarIncidencias();

            //Abrir archvio
            gestionar.abrirXMLDOM(archivo);

            //Listar atributo id y nodo titulo
            List<String> idYTitulo = new ArrayList<>();

            idYTitulo = gestionar.listarIdYTitulo();
            for (String string : idYTitulo) {
                System.out.println(string);
            }

            //ContarResumen
            List<String> contar = new ArrayList<>();
            contar = gestionar.contarResumenEstado();
            for (String string : contar) {
                System.out.println(string);
            }

            //ObtenerDatos
            String datos;
            datos = gestionar.obtenerDatosReportante("INC002");
            System.out.println(datos);

            //listarEtiquetasMeta
            List<String> etiquetas = new ArrayList<>();
            etiquetas = gestionar.listarEtiquetasMeta("INC001");
            for (String string : etiquetas) {
                System.out.println(string);
            }

            //CalcularMediaSeveridad
            Double media = gestionar.calcularMediaSeveridad();
            System.out.println("La media aritmetica es " + media);

            //ListaSeveridad
            List<String> seve = new ArrayList<>();
            seve = gestionar.listarPorSeveridadMinima(media);
            for (String string : seve) {
                System.out.println(string);
            }

            //filtarPorTipo
            System.out.println("Filtrado");
            List<String> tipo = new ArrayList<>();
            tipo = gestionar.filtarPorTipo("HardWare");
            for (String string : tipo) {
                System.out.println(string);
            }
        } catch (Exception e) {
        }
    }

}
