/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Controller;


import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import lk.ijse.electricshop.App;



public class DashboardController implements Initializable{
    
  
    
    @FXML
    private AnchorPane mainContent;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        System.out.println("Layout is loaded!");
        
        
    }  
   
   
    
    
    @FXML
    private void clickStockNav() throws IOException {
        Parent customerFXML = App.loadFXML("stock");
        mainContent.getChildren().setAll(customerFXML);
    }
    
    @FXML
    private void clickCustomerNav() throws IOException {
        Parent customerFXML = App.loadFXML("customer");
        mainContent.getChildren().setAll(customerFXML);
    }
    @FXML
    private void clickSalespersonNav() throws IOException {
        Parent customerFXML = App.loadFXML("salesperson");
        mainContent.getChildren().setAll(customerFXML);
    }
   
    @FXML
    private void clickPaymentNav() throws IOException {
        Parent customerFXML = App.loadFXML("payment");
        mainContent.getChildren().setAll(customerFXML);
    }
    @FXML
    private void clickOrderNav() throws IOException {
        Parent customerFXML = App.loadFXML("order");
        mainContent.getChildren().setAll(customerFXML);
    }
    @FXML
    private void clickLogoutNav() throws IOException{
       
        
            App.setRoot("login");
              
       
    }
    

    
     
     
}
    
    
    




