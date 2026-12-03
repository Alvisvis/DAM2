/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package archivosandroid;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import org.w3c.dom.Document;

/**
 *
 * @author 2DAM
 */
public class ArchivosAndroid {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            File ficheroXML = new File("proyectosAndroid.xml");

            GestionarProyectoAndroid gestion = new GestionarProyectoAndroid();

            gestion.abrirXMLDOM(ficheroXML);

            //1- listar id y titulo
            System.out.println("Listar Id y Titulos");
            List<String> idYTitulo = gestion.listarIdYTitulo();
            for (String string : idYTitulo) {
                System.out.println(string);
            }

            //2- Contar y mostrar entregados
            System.out.println("Entregados");
            String cuenta = gestion.cuentaProyectosYCompruebaEntregados();
            System.out.println(cuenta);

            //3- Mostrar alumno
            System.out.println("Entregados");
            List<String> nombreEmail = gestion.nombreYEmailDe("P002");

            System.out.println("Nombre: " + nombreEmail.get(0));
            System.out.println("Email: " + nombreEmail.get(1));

            //10-Aumentar la nota de un proyecto
            gestion.aumentarNotaProyecto("P004", 1.0);

            //11-aÑADE UN NUEVO PROYECTO
            List<String> componentesP006 = Arrays.asList("UI:Activity", "persistencia:SharedPreferences");
            List<String> archivosP006 = Arrays.asList("src/NewActivity.java", "res/layout/activity_new.xml");
            gestion.anadirProyecto("P006", true, "Java", "8.0", "Juan Antonio", "juan@gmail.com", "2DAM", "App de cine", "Cine gratuito app", "2026-12-3", componentesP006, archivosP006);
            
            //12-AÑADA UN NUEVO ARCHIVO A UN PROYECTO 
            gestion.anadirArchivoAlProyecto("P004", "src/SegundoActivity.java");
            
            //14 
            File xmlActualizado = new File("proyectoAndroidNuevo.xml");
            gestion.guardarDocumento(xmlActualizado);
            
            File archivoCSV = new File("proyectos.csv");
            gestion.generarCSV(archivoCSV);
        } catch (Exception e) {
            e.getMessage();
        }

    }

}
