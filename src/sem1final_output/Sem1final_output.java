/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sem1final_output;

import java.util.HashMap;


/**
 *
 * @author SHANE
 */
public class Sem1final_output {

    public static void main(String[] args) { 
    User_Password info = new User_Password();
    HashMap<String, String> loginInfo = info.getLoginInfo();
    class2 gui = new class2(loginInfo);
    gui.setVisible(true);
    }
    
}
