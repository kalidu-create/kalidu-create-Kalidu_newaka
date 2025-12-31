/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Controller;







import lk.ijse.electricshop.Db.Dbconnection;
import lk.ijse.electricshop.Dto.CustomerDto;
import lk.ijse.electricshop.Model.Customermodel;
import java.net.URL;
import javafx.event.ActionEvent;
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




public class CustomerController  implements Initializable{  
    
    
    @FXML
    private TextField txtidfd;
    @FXML
    private TextField txtnamefd;
    @FXML
    private TextField txtcontactcusfd;
   
    @FXML
    private TableView tableCustomer;
    
    
    @FXML
    
    private TableColumn tblid;
    
    @FXML
    
    private TableColumn tblname;
    
    @FXML
    
    private TableColumn tblccuntnum;
    
    
    
    
    
    
    
    
    
    
    
   
    @Override
    public void initialize(URL url, ResourceBundle rb) {
     
        
        tblid.setCellValueFactory(new PropertyValueFactory<>("client_id"));
        tblname.setCellValueFactory(new PropertyValueFactory<>("client_name"));
        tblccuntnum.setCellValueFactory(new PropertyValueFactory<>("contactnumber"));
      
        
        loadCustomerTable();
        
    }

    
    private final Customermodel customerModel = new Customermodel();
    
    @FXML
    private void saveCustomer() {
      
        String client_name = txtnamefd.getText();
        String contactnumber  = txtcontactcusfd.getText();
        
       
        
        System.out.println(client_name );
        
        try {
            
            
            Customermodel customermodel =new Customermodel();
            boolean isSave =customermodel.saveCustomer(client_name,contactnumber);
            
             if(isSave) {
                 
                 Alert alert = new Alert(Alert.AlertType.INFORMATION);
                 alert.setTitle("Customer Mgt");
                 alert.setHeaderText("Customer saved successfully!");
                 alert.show();
                 resetFeild();
                 loadCustomerTable();
                 
             } else {
                 
                 Alert alert = new Alert(Alert.AlertType.ERROR);
                 alert.setTitle("Customer Mgt");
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
                String client_id = txtidfd.getText();
                

                Dbconnection dbc = Dbconnection.getInstance();
                Connection conn = dbc.getConnection();
                String sql = "SELECT * FROM Client WHERE client_id=?";
                
                PreparedStatement ptsm = conn.prepareStatement(sql);
                ptsm.setInt(1, Integer.parseInt(client_id));
                
                
            
                ResultSet rs = ptsm.executeQuery();
                
                if(rs.next()) {
                    int cusid = rs.getInt("client_id");
                    String cusName = rs.getString("client_name");
                    String cusContact = rs.getString("contactnumber");
                   
                
                    txtnamefd.setText(cusName);
                    txtcontactcusfd.setText(cusContact);
                   
                   
                } else {
                    new Alert(Alert.AlertType.ERROR, "Customer not found!").show();
                }
            }
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
        
    
        
       
      
        
    }
     
     @FXML
     private void updateCustomer() {
         String client_id =txtidfd.getText();
         String client_name = txtnamefd.getText();
         String contactnumber  = txtcontactcusfd.getText();
          
         
         
           try {
               Customermodel customermodel =new Customermodel();
               boolean isSave =customermodel.updateCustomer(Integer.parseInt(client_id),client_name,contactnumber);
                
                if (isSave) {
                     Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Customer Mgt");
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
         
         
            String client_id=txtidfd.getText();
        
           try {
                
               Customermodel customermodel =new Customermodel();
               boolean isSave =customermodel.deleteCustomer( Integer.parseInt(client_id));
                
                if (isSave) {
                     Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Customer Mgt");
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
         
         txtidfd.setText("");
         txtnamefd.setText("");
         txtcontactcusfd.setText("");
         
         
         
         
         
         
         
         
         
     }
     
     
      private void loadCustomerTable() {
    
          try {
        
            List<CustomerDto> customerList = customerModel.getAllCustomers();
            
            ObservableList<CustomerDto> obList = FXCollections.observableArrayList();
            
            for (CustomerDto customerDTO : customerList) {
                obList.add(customerDTO);
            }
            
            tableCustomer.setItems(obList);
            
        } catch(Exception e) {
            e.printStackTrace();
        }
        
    }
     @FXML
    private void handlePrint(ActionEvent event) {
        try {
        
            customerModel.printCustomerReport();
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
     
     
}