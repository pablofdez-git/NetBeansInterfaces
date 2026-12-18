package com.mycompany.toggleswitchpersonalizado;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.UIManager;
import javax.swing.JComponent;

/**
 *
 * @author Alumno
 */

public class ToggleSwitch extends JComponent {
    // MODELO: estado interno
    private boolean selected = false;
    
    // CONTROLADOR: captura de la interacción física
    public ToggleSwitch() {
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                if (isEnabled() && contains(e.getPoint())) {
                    setSelected(!isSelected());
                    fireActionPerformed();
                }
            }
        });
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        if (this.selected != selected) {
            boolean oldSelected = this.selected;
            this.selected = selected;
            // Emisión: avisar a los escuchadores de la propiedad
            firePropertyChange("selected", oldSelected, selected);
            repaint();
        }
    }
    

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(50, 25);
    }

        // VISTA: dibuja el estado actual
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int width = getWidth();
        int height = getHeight();
        // Colores de la pista consultados al tema activo con respaldo (fallback)
        Color bgOn = UIManager.getColor("Component.focusColor");
        if (bgOn == null) {
            bgOn = new Color(0, 122, 255);
        }
        Color bgOff = UIManager.getColor("Button.borderColor");
        if (bgOff == null) {
            bgOff = Color.GRAY;
        }
        g2.setColor(selected ? bgOn : bgOff);
        g2.fillRoundRect(0, 0, width, height, height, height);
        // El pulgar se mantiene blanco por decisión estética de diseño
        int margin = 3;
        int diameter = height - (margin * 2);
        int x = selected ? (width - diameter - margin) : margin;
        g2.setColor(Color.WHITE);
        g2.fillOval(x, margin, diameter, diameter);
        g2.dispose();
    }
    
        // Registro y emisión de eventos de acción
    public void addActionListener(ActionListener l) {
        listenerList.add(ActionListener.class, l);
    }

    public void removeActionListener(ActionListener l) {
        listenerList.remove(ActionListener.class, l);
    }

    private void fireActionPerformed() {
        ActionEvent e = new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "toggle");
        for (ActionListener l : listenerList.getListeners(ActionListener.class)) {
            l.actionPerformed(e);
        }
    }
}