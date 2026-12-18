package com.mycompany.toggleswitchpersonalizado;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.FlatDarkLaf;
/**
 *
 * @author Alumno
 */
public class FormularioPrueba extends JFrame {
    

    public FormularioPrueba() {
        setTitle("Prueba ToggleSwitch");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        
        ToggleSwitch miToggle = new ToggleSwitch();
        //miToggle.setSelected(true);
        add(miToggle);

        miToggle.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            @Override
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                // Cláusula de guardia: solo reaccionamos a la propiedad "selected"
                if (!"selected".equals(evt.getPropertyName())) {
                    return;
                }
                System.out.println("PropertyChange -> nuevo estado: " + miToggle.isSelected());
            }
        });
        miToggle.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                System.out.println("ActionListener -> el usuario ha hecho clic.");
            }
        });

        pack();
        setLocationRelativeTo(null); // Centrar en pantalla
}
    public static void main(String[] args) {
        //FlatLightLaf.setup(); // Prueba también con FlatDarkLaf.setup();
        FlatDarkLaf.setup();
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormularioPrueba().setVisible(true);
            }
        });
    }
}