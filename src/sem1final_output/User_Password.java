/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sem1final_output;
import java.util.HashMap;z
/**
 *
 * @author SHANE
 */
public class User_Password {
    HashMap<String, String> logininfo = new HashMap<>();
    
    User_Password(){
        logininfo.put("Jamie", "meme");
        logininfo.put("Maria","song");
        logininfo.put("John", "abc123");   
    }    
    protected HashMap getLoginInfo() {
    return logininfo;
    }
}
