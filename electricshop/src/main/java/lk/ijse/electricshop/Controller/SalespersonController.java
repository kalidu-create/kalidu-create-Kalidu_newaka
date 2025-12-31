/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Controller;



import java.io.IOException;
import lk.ijse.electricshop.Db.Dbconnection;
import lk.ijse.electricshop.Dto.SalespersonDto;
import lk.ijse.electricshop.Model.Salespersonmodel;
import lk.ijse.electricshop.*;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;




public class SalespersonController  implements Initializable{  
    
    
    @FXML
    private TextField txtsidfd;
    @FXML
    private TextField txtsnamefd;
   
    @FXML
    private TextField txtContactsalefd;
   
    @FXML
    private TableView tableCustomer;
    
    
    @FXML
    
    private TableColumn tblsid;
    
    @FXML
    
    private TableColumn tblsname;
    
    
    @FXML
    
    private TableColumn tblSalecontact;
    
    
    
   
    
    
    
  
    
    
    
    
    
    
    
    
   
    @Override
    public void initialize(URL url, ResourceBundle rb) {
     
        
        tblsid.setCellValueFactory(new PropertyValueFactory<>("sale_id"));
        tblsname.setCellValueFactory(new PropertyValueFactory<>("sale_name"));
        tblSalecontact.setCellValueFactory(new PropertyValueFactory<>("contactnumber"));
      
        
        loadCustomerTable();
        
    }

    
    private final Salespersonmodel customerModel = new  Salespersonmodel();
    
    
    @FXML
    private void saveCustomer() {
      
        String sale_name = txtsnamefd.getText();
        String contactnumber = txtContactsalefd.getText();
       
        
        System.out.println(sale_name );
        
        try {
            
            
           Salespersonmodel customermodel =new Salespersonmodel();
            boolean isSave =customermodel.saveCustomer(sale_name,contactnumber);
            
             if(isSave) {
                 
                 Alert alert = new Alert(Alert.AlertType.INFORMATION);
                 alert.setTitle("SalesPerson Mgt");
                 alert.setHeaderText("SalesPerson saved successfully!");
                 alert.show();
                 resetFeild();
                 loadCustomerTable();
                 
                 
             } else {
                 
                 Alert alert = new Alert(Alert.AlertType.ERROR);
                 alert.setTitle("SalesPerson Mgt");
                 alert.setHeaderText("Something went wrong!");
                 alert.show();
                 
             }
             
        } catch(Exception e) {
            e.printStackTrace();
        }
        
        System.out.println("Saved!!!");
        
    }
        
    @FXML
     private void handleCustomer(KeyEvent event) {
         
           try {
            if(event.getCode() == KeyCode.ENTER) {
                String sale_id = txtsidfd.getText();

                Dbconnection dbc = Dbconnection.getInstance();
                Connection conn = dbc.getConnection();
                String sql = "SELECT * FROM SalesPerson WHERE sale_id=?";
                
                PreparedStatement ptsm = conn.prepareStatement(sql);
                ptsm.setInt(1, Integer.parseInt(sale_id));
                
                
            
                ResultSet rs = ptsm.executeQuery();
                
                if(rs.next()) {
                    int cusid = rs.getInt("sale_id");
                    String cusName = rs.getString("sale_name");
                    String cusContact = rs.getString("contactnumber");
                   
                
                    txtsnamefd.setText(cusName);
                    txtContactsalefd.setText(cusContact);
                   
                } else {
                    new Alert(Alert.AlertType.ERROR, "SalesPerson not found!").show();
                }
            }
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
        
    
        
       
      
        
    }
     
     @FXML
     private void updateCustomer() {
         String  sale_id =txtsidfd.getText();
         String sale_name = txtsnamefd.getText();
         String contactnumber = txtContactsalefd.getText();
         
         
           try {
               Salespersonmodel customermodel =new Salespersonmodel();
               boolean isSave =customermodel.updateCustomer(Integer.parseInt(sale_id),sale_name,contactnumber);
                
                if (isSave) {
                     Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("SalesPerson Mgt");
                    alert.setHeaderText("update successfully!");
                    alert.show();
                    resetFeild();
                   
               }else{ Alert alert = new Alert(Alert.AlertType.ERROR);
                 alert.setTitle("update message");
                 alert.setHeaderText("Something went wrong!");
                 alert.show();
                    
                    
                }
                
               
                
               
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
        
    
        
       
      
        
    }
     
      @FXML
     private void deleteCustomer() {
         
         
            String sale_id=txtsidfd.getText();
        
           try {
                
               Salespersonmodel customermodel =new Salespersonmodel();
               boolean isSave =customermodel.deleteCustomer(Integer.parseInt(sale_id));
                
                if (isSave) {
                     Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("SalesPerson Mgt");
                    alert.setHeaderText("delete successfully!");
                    alert.show();
                   
                    resetFeild();
               }else{ Alert alert = new Alert(Alert.AlertType.ERROR);
                 alert.setTitle("update message");
                 alert.setHeaderText("Something went wrong!");
                 alert.show();
                    
                    
                }
                 
               
                
               
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
        
    
        
       
      
        
    }
     @FXML
     private void resetCustomer(){
         
         
         resetFeild();
         
         
         
     }
     
     private void resetFeild(){
         
         txtsidfd.setText("");
         txtsnamefd.setText("");
         txtContactsalefd.setText("");
         
         
         
         
         
         
         
         
         
         
     }
     
     
      private void loadCustomerTable() {
    
          try {
        
            List<SalespersonDto> customerList = customerModel.getAllCustomers();
            
            ObservableList<SalespersonDto> obList = FXCollections.observableArrayList();
            
            for (SalespersonDto customerDTO : customerList) {
                obList.add(customerDTO);
            }
            
            tableCustomer.setItems(obList);
            
        } catch(Exception e) {
            e.printStackTrace();
        }
        
    }
     
     
}
    

