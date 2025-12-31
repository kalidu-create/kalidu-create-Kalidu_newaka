/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package lk.ijse.electricshop.Controller;



import lk.ijse.electricshop.*;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


public class LoginController {

    @FXML
    private TextField unamefd;
    
    @FXML
    private PasswordField upsswdfd;
           
    @FXML
    private void login()  throws IOException{
        
        String realUsername = "Namal";
        String realPassword = "namal12";
        
        String username = unamefd.getText();
        String password = upsswdfd.getText();
        
        if(username.equals(realUsername) && password.equals(realPassword)) {
        
            System.out.println("Logged-in successfully!");
            
            App.setRoot("dashboard");
            
            
            
        } else {
            
            System.out.println("Invalid username or password!");
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login message");
            alert.setHeaderText("Invalid username or password!");
            alert.show();
        
        }
        
    }
    
}
        
        
        
   

    
      
    

