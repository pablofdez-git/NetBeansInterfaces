/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import com.formdev.flatlaf.FlatLightLaf;
import com.mycompany.pablofernandez_tarea23.controller.PrincipalController;
import com.mycompany.pablofernandez_tarea23.model.GestionAcreditaciones;
import com.mycompany.pablofernandez_tarea23.view.VentanaPrincipal;
import javax.swing.SwingUtilities;
/**
 *
 * @author pablo
 */
public class Main {
    
    public static void main(String[] args) {
        FlatLightLaf.setup();
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                GestionAcreditaciones modelo = new GestionAcreditaciones();
                VentanaPrincipal vista = new VentanaPrincipal();
                new PrincipalController(modelo, vista);
                vista.setVisible(true);
            }
        });
    }
}