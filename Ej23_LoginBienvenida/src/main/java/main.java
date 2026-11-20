import com.formdev.flatlaf.FlatLightLaf;
import com.mycompany.ej23_loginbienvenida.controller.LoginController;
import com.mycompany.ej23_loginbienvenida.model.GestionUsuarios;
import com.mycompany.ej23_loginbienvenida.view.VentanaLogin;
import javax.swing.SwingUtilities;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class main {
    
    public static void main(String[] args) {
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                GestionUsuarios modelo = new GestionUsuarios();
                VentanaLogin vista = new VentanaLogin();
                new LoginController(modelo, vista);
                vista.setVisible(true);
            }
        });
    }
}
