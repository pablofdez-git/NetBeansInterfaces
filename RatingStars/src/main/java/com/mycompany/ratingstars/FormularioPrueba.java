package com.mycompany.ratingstars;


import com.formdev.flatlaf.FlatLightLaf;
import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Alumno
 */
public class FormularioPrueba extends JFrame{
    
    public FormularioPrueba(){
        setTitle("Prueba RatingStars");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        RatingStars miRating = new RatingStars();
        JLabel lblValoracion = new JLabel("Valoración: 0 de 5 estrellas");

        miRating.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            @Override
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                if (!"rating".equals(evt.getPropertyName())) {
                    return;
                }
                lblValoracion.setText("Valoración: " + miRating.getRating()
                        + " de " + miRating.getMaxStars() + " estrellas");
            }
        });

        add(miRating);
        add(lblValoracion);

        pack();
        setLocationRelativeTo(null);
    }
    
    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormularioPrueba().setVisible(true);
            }
        });
    }
}
