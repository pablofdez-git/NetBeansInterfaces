/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import com.formdev.flatlaf.FlatLightLaf;
import com.mycompany.pablofernandez_tarea22.controller.EditorController;
import com.mycompany.pablofernandez_tarea22.model.ContadorTexto;
import com.mycompany.pablofernandez_tarea22.model.GestorArchivos;
import com.mycompany.pablofernandez_tarea22.view.VentanaEditor;
import javax.swing.SwingUtilities;

/**
 *
 * @author Pablo Fernandez
 */
public class Main {
    public static void main(String[] args) {
        // FlatLaf debe configurarse ANTES de crear cualquier ventana
        FlatLightLaf.setup();
        
        // La interfaz se crea en el hilo de eventos de Swing (EDT)
        SwingUtilities.invokeLater(() -> {
            GestorArchivos gestorArchivos = new GestorArchivos();   // Modelo: lectura/escritura de archivos
            ContadorTexto contador = new ContadorTexto();           // Modelo: líneas, palabras y caracteres
            VentanaEditor vista = new VentanaEditor();              // Vista
            new EditorController(gestorArchivos, contador, vista);  // Controlador: conecta todo
            vista.setVisible(true);
        });
        
    }
}
