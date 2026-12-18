package Main;


import com.formdev.flatlaf.FlatLightLaf;
import com.mycompany.ejercicioguiadomvc.controller.TareaController;
import com.mycompany.ejercicioguiadomvc.model.GestionTareas;
import com.mycompany.ejercicioguiadomvc.view.VistaTareas;
import javax.swing.SwingUtilities;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author AidaRdgz
 */
public class Main {
    
    public static void main(String[] args) {
        FlatLightLaf.setup();
        
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                GestionTareas modelo = new GestionTareas();
                VistaTareas vista = new VistaTareas();
                new TareaController(modelo, vista);
                vista.setVisible(true);
            }
        });
    }
    
}
