/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NewClass1;

import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

/**
 *
 * @author SHANE
 */
public class class1 extends JFrame{
        class1() {
            
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setTitle("This Computer is compromised!");
        this.setSize(420,420);
        this.setVisible(true);
        
        ImageIcon image = new ImageIcon("testing.jpg");
        this.setIconImage(image.getImage());
        this.getContentPane().setBackground(new Color(0,255,190));
    }
        }
    

