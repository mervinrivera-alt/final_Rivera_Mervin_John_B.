/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sem1final_output;
import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import java.awt.Image;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
/**
 *
 * @author SHANE
 */
public class CeoClass extends JFrame{ 
    ImageIcon image = new ImageIcon("face.png");
    ImageIcon button = new ImageIcon("schedule.png");
    ImageIcon button2 = new ImageIcon("bell.png");
    ImageIcon button3 =new ImageIcon("Attendance.png");
    JLabel label1 = new JLabel();
    custombutton sched = new custombutton("");
    custombutton notif = new custombutton("");
    custombutton atten = new custombutton("");
    JPanel panel = new JPanel();
    private final HashMap<String, String> loginData;
    JButton out = new JButton("Logout");
    
    CeoClass(HashMap<String, String> data) {
    this.loginData = data;
    Image image2 = this.image.getImage();
    Image newimage = image2.getScaledInstance(500,500, java.awt.Image.SCALE_SMOOTH);
    ImageIcon image1 = new ImageIcon(newimage);
    Image image3 = button.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
    ImageIcon scaledimage3 = new ImageIcon(image3);
    Image image4 = button2.getImage().getScaledInstance(120, 80, Image.SCALE_SMOOTH);
    ImageIcon scaledimage4 = new ImageIcon(image4);
    Image image5 = button3.getImage().getScaledInstance(120, 80, Image.SCALE_SMOOTH);
    ImageIcon scaledimage5 = new ImageIcon(image5);    
        
    JLabel label = new JLabel("Welcome Boss Jamie"); 
    label.setBounds(150, 10, 300, 50);
    label.setFont(new Font("Arial", Font.BOLD, 20));
    label.setForeground(Color.WHITE);
    label1.setIcon(image1);
    label1.setVisible(true);
    label1.setBounds(0, 0, 500, 500);    
    
    sched.setIcon(scaledimage3);
    sched.setBounds(100, 150, 70, 80);
    sched.setBackground(Color.white);
    sched.setBorderPainted(false);      
    sched.setContentAreaFilled(false);  
    sched.setFocusPainted(false);       
    sched.setOpaque(false);
    
    notif.setIcon(scaledimage4);
    notif.setBounds(200, 150, 70, 80);
    notif.setBackground(Color.white);
    notif.setBorderPainted(false);      
    notif.setContentAreaFilled(false); 
    notif.setFocusPainted(false);      
    notif.setOpaque(false);
    
    atten.setIcon(scaledimage5);
    atten.setBounds(300, 150, 70, 80);
    atten.setBackground(Color.white);
    atten.setBorderPainted(false);      
    atten.setContentAreaFilled(false);  
    atten.setFocusPainted(false);      
    atten.setOpaque(false);
    atten.addActionListener(e -> {
    Attendance(); });
    
    panel.setBackground(new Color(0,255,255,100));
    panel.setVisible(true);
    panel.setLayout(null);
    panel.setBounds(50,100,380,180);
    
    out.setBounds(200, 240, 80, 30); // Top right corner
    out.setForeground(Color.black);
    out.setFocusable(false);
    out.addActionListener(e -> {
        int choice = JOptionPane.showConfirmDialog(null, "Are you sure you want to log out ","Log out",JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
        this.dispose();
        new class2(loginData).setVisible(true);}
    });
    
    this.add(label);
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    this.setSize(500,500);
    this.setLayout(null);
    this.setLocationRelativeTo(null);
    this.add(out);
    this.add(atten);
    this.add(notif);
    this.add(sched);
    this.add(label);  
    this.add(panel);
    this.add(label1); 
    this.setVisible(true);
    }
    public void Attendance() {
    try {
    FileReader attendance = new FileReader("login_history.txt");
    BufferedReader BR = new BufferedReader(attendance);
    StringBuilder SB = new StringBuilder();
    String line;
    while ((line = BR.readLine()) != null) {
    SB.append(line).append("\n");
    }
    BR.close();
    JTextArea text = new JTextArea(SB.toString());
    text.setEditable(false); // Make it read-only
    text.setRows(20);        // Set height
    text.setColumns(50);     // Set width}}
    JScrollPane scroll = new JScrollPane(text);
    JOptionPane.showMessageDialog(null, scroll, "Attendance Log", JOptionPane.INFORMATION_MESSAGE);
} catch (Exception e) {
        JOptionPane.showMessageDialog(null, "No attendance records found yet!");
    }
  }
}
