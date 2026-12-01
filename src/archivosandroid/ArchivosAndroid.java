/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package archivosandroid;

import java.io.File;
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
        } catch (Exception e) {
            e.getMessage();
        }

    }

}
