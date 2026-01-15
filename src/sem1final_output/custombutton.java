/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sem1final_output;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Shape;
import java.awt.geom.Ellipse2D;
import javax.swing.*;
/**
 *
 * @author SHANE
 */
public class custombutton extends JButton{
    Shape shape;
    public custombutton(String label) {
        super(label);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        
 }
    @Override
    protected void paintComponent(Graphics g) {
     if (getModel().isArmed()) {
     g.setColor(Color.lightGray);
     } else  { 
     g.setColor(getBackground());
     }
    g.fillOval(0,0,getSize().width -1, getSize().height -1);
    super.paintComponent(g);
    } 
    @Override 
    protected void paintBorder(Graphics g) {
    g.setColor(getForeground());
    g.drawOval(0,0,getSize().width - 1, getSize().height - 1);
    }
    @Override 
    public boolean contains(int x, int y) {
    if (shape == null || !shape.getBounds().equals(getBounds())){
        shape = new Ellipse2D.Float(0, 0, getWidth(), getHeight());
    }
    return shape.contains(x,y );
    }
}
