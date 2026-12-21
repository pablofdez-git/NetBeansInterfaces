package com.mycompany.ratingstars;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import java.util.Objects;
import javax.swing.JComponent;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.UIManager;


public class RatingStars extends JComponent {
    // MODELO
    private int rating = 0;
    private int maxStars = 5;
    private int starSize = 24;
    private Color starColor = new Color(255, 193, 7);
    private static final int GAP = 4; // separación entre estrellas

    public int getRating() { return rating; }
    public int getMaxStars() { return maxStars; }
    public int getStarSize() { return starSize; }
    public Color getStarColor() { return starColor; }

    @Override
    public Dimension getPreferredSize() {
        int ancho = maxStars * starSize + (maxStars - 1) * GAP;
        return new Dimension(ancho, starSize);
    }

    // Estrella de 5 puntas dentro de un cuadrado de lado 'size'
    private Path2D crearEstrella(double x, double y, double size) {
        double cx = x + size / 2;
        double cy = y + size / 2;
        double rExt = size / 2;      // radio de las puntas
        double rInt = rExt * 0.4;    // radio de los huecos
        Path2D estrella = new Path2D.Double();
        for (int i = 0; i < 10; i++) {
            double r = (i % 2 == 0) ? rExt : rInt;
            double angulo = Math.toRadians(-90 + i * 36);
            double px = cx + r * Math.cos(angulo);
            double py = cy + r * Math.sin(angulo);
            if (i == 0) {
                estrella.moveTo(px, py);
            } else {
                estrella.lineTo(px, py);
            }
        }
        estrella.closePath();
        return estrella;
    }
    
    // VISTA
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Color de las inactivas consultado al tema, con respaldo
        Color colorInactiva = UIManager.getColor("Component.borderColor");
        if (colorInactiva == null) {
            colorInactiva = Color.LIGHT_GRAY;
        }
        for (int i = 0; i < maxStars; i++) {
            int x = i * (starSize + GAP);
            Path2D estrella = crearEstrella(x, 0, starSize);
            g2.setColor(i < rating ? starColor : colorInactiva);
            g2.fill(estrella);
        }
        g2.dispose();
    }
    
    public void setRating(int rating){
        rating = Math.max(0, Math.min(rating, maxStars));       //Acota entre 5 y 0 
        if(this.rating != rating){                                   //Comprueba si cambia el valor
            int oldRating = this.rating;                        //Valor viejo para el firePropertyChange
            this.rating = rating;                               //Nuevo valor
            firePropertyChange("rating", oldRating, rating);
            repaint();                                          //Repinta
        }
    }
    
    public void setStarSize(int starSize){
        starSize = Math.max(12, starSize);                          //Minimo 12px
        if(this.starSize != starSize){                              
            int oldStarSize = this.starSize;
            this.starSize = starSize;                          
            firePropertyChange("starSize", oldStarSize, starSize);
            revalidate();                                           //Cambia el tamaño: el layout recalcula getPreferredSize()            
            repaint();
        }
    }
    
    public void setMaxStars(int maxStars){
        maxStars = Math.max(1, maxStars);                           //Minimo 1 estrella
        if(this.maxStars != maxStars){
            int oldMaxStars = this.maxStars;
            this.maxStars = maxStars;
            setRating(rating);
            firePropertyChange("maxStars", oldMaxStars, maxStars);
            revalidate();
            repaint();
        }
    }
    
    public void setStarColor(Color starColor) {
        if(!Objects.equals(this.starColor, starColor)){
            Color oldstarColor = this.starColor;
            this.starColor = starColor;
            firePropertyChange("starColor", oldstarColor, starColor);
            repaint();
        }
    }
    
    // CONTROLADOR
    public RatingStars() {
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                if (isEnabled() && contains(e.getPoint())) {
                    int estrella = e.getX() / (starSize + GAP) + 1;             //Determina que estrella se pinta
                    setRating(estrella);
                }
            }
        });
    }
    
}