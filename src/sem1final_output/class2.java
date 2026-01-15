/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sem1final_output;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.util.HashMap;
import java.util.Date;
import javax.swing.Timer;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
/**
 *
 * @author SHANE
 */
public class class2 extends JFrame implements ActionListener{
    HashMap<String, String> logininfo = new HashMap<>();
    
        int failedAttempts = 0;           // Counts current mistakes
        long lockoutEndTime = 0;          // Stores the exact time when the ban ends
        final int MAX_TRIES = 3;          // How many tries allowed?
        final int BAN_TIME_MINUTES = 5;
        JPasswordField userpass = new JPasswordField();
        JPasswordField password = new JPasswordField();
        JButton login = new JButton("Login");
        ImageIcon original = new ImageIcon("background.png");
        ImageIcon Original1 = new ImageIcon("LOGO2.png");
        JLabel label = new JLabel();
        JLabel label1 = new JLabel();
        JLabel label2 = new JLabel();
        JLabel label3 = new JLabel();
        JLabel messagelabel = new JLabel();
        JLabel timelabel = new JLabel();
        String user = String.valueOf(userpass.getPassword());
        
    class2(HashMap<String, String> LogIn ){
        logininfo = LogIn;
        login.addActionListener(this);
        Image image1 = original.getImage();
        Image image2 = Original1.getImage();
        Image newpng = image1.getScaledInstance(502,502, java.awt.Image.SCALE_SMOOTH);
        Image newpng2 = image2.getScaledInstance(500, 400, java.awt.Image.SCALE_SMOOTH);
        ImageIcon image = new ImageIcon(newpng);
        ImageIcon image3 = new ImageIcon(newpng2);
        
        label.setText("Password:");
        label.setFont(new Font("Times New Roman",Font.BOLD,15));
        label.setForeground(new Color(255,255,255));
        label.setVisible(true);
        label.setLayout(null);
        label.setBounds(140, 265, 80, 40);
        label.setOpaque(false);
        label.setBackground(Color.blue);

        label1.setIcon(image);
        label1.setVisible(true);
        label1.setBounds(0,0,502,502);
        label2.setIcon(image3);
        label2.setVisible(true);
        label2.setBounds(5,0,500,400);

        label3.setVisible(true);
        label3.setText("Employee User:");
        label3.setFont(new Font("Times New Roman",Font.BOLD,15));
        label3.setForeground(new Color(255,255,255));
        label3.setBounds(105, 235, 115, 30);
        label3.setOpaque(false);
        label3.setBackground(Color.blue);
        
        timelabel.setFont(new Font("Arial", Font.BOLD, 30));
        timelabel.setForeground(Color.CYAN);
        timelabel.setBounds(300, 10, 200, 50); // Position it below the welcome text
               Timer timer = new Timer(1000, (ActionEvent e) -> {
            // Get current time
            Date now = new Date();
            // Format it (hh:mm:ss a) -> "12:30:45 PM"
            SimpleDateFormat formatter = new SimpleDateFormat("hh:mm:ss a");
            String timeText = formatter.format(now);
            
            // Update the label
            timelabel.setText(timeText);
        });
        timer.start(); // Don't forget to start it!
        
        userpass.setBounds(225, 243, 100, 20);
        userpass.setEchoChar((char)0);
        password.setBounds(225, 276 , 100, 20);
        
        login.setBounds(240, 315, 70, 20);
        login.setFocusable(false);
        
        messagelabel.setVisible(false); // Hide it until they click
       
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//set the this to be exit the application
        this.setResizable(false);//set that the thiss will not change its size
        this.setTitle("Final Output");//set to title the this
        this.setSize(512,512);//set the size of the this
        this.setLocationRelativeTo(null);
        this.setVisible(true);//set to make the this visible
        this.getContentPane().setBackground(new Color(0,0,0));//set to change the color of the background
        this.setLayout(null);
        this.add(timelabel);
        this.add(login);
        this.add(userpass);
        this.add(password); 
        this.add(messagelabel);
        this.add(label);
        this.add(label3); 
        this.add(label2);
        this.add(label1);
       
        
        }
    public void class2Login(String name) {
        try {
        Date now = new Date();
        SimpleDateFormat today = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String Timestamp = today.format(now);
        
        java.io.FileWriter history = new FileWriter("login_history.txt", true);
        java.io.PrintWriter write = new PrintWriter(history);
        write.println("[" + Timestamp + "] User: " + name);
        write.close();
        System.out.println("Login successfully recorded");
        } catch (IOException e) {
        System.out.println("Error recording login: " + e.getMessage());
    }
    }
    /**
     *
     * @param e
     */
    @Override
    public void actionPerformed(ActionEvent e) {
       if(e.getSource()==login) { 
           long currentTime = System.currentTimeMillis();
           if (currentTime < lockoutEndTime) {
            // Calculate how much time is left
            long timeLeftMillis = lockoutEndTime - currentTime;
            long minutesLeft = (timeLeftMillis / 1000) / 60;
            long secondsLeft = (timeLeftMillis / 1000) % 60;
            
            messagelabel.setForeground(Color.RED);
            messagelabel.setText("Banned: Wait " + minutesLeft + "m " + secondsLeft + "s");
            messagelabel.setVisible(true);
            return;
        }
           String Password = userpass.getText();
           String password1 = String.valueOf(password.getPassword());
           boolean loginSuccessful = false;
           if(logininfo.containsKey(Password)) {
             if(logininfo.get(Password).equals(password1)){
                 loginSuccessful = true;
             }
           }
             
             if(loginSuccessful) {
                 failedAttempts = 0;
                 messagelabel.setForeground(Color.GREEN);
                 messagelabel.setText("Login Success");
                 messagelabel.setBounds(200, 350, 200, 30); // You must set this!
                 messagelabel.setVisible(true);
                 label3.setForeground(new Color(255,255,255));
                 label.setForeground(new Color(255,255,255));
                 class2Login(Password);
                 if (Password.equals("Jamie")) {
                 new CeoClass(logininfo) ; 
                 }
                 else { 
                 new EmployeeClass(logininfo);
                 }
                 this.dispose();
             } else { 
                 failedAttempts++;
                 int triesLeft = MAX_TRIES - failedAttempts;
                 if (triesLeft <= 0) {
                 lockoutEndTime = System.currentTimeMillis() + (BAN_TIME_MINUTES * 60 * 1000);
                 messagelabel.setForeground(Color.red);
                 messagelabel.setText("Max tries Ban for 5 Minutes!");
                 failedAttempts = 0;}
              else {
                 label3.setForeground(Color.RED);
                 label.setForeground(Color.RED);
                 messagelabel.setForeground(Color.RED);
                 messagelabel.setText("Login Failed! \nTRY AGAIN");
                 messagelabel.setBounds(200, 350, 200, 30); // You must set this!
                 messagelabel.setVisible(true);
                 label3.setForeground(Color.RED);
                     }
                 messagelabel.setVisible(true);
               }
       }
    }
}
        
    

    
