/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package lk.ijse.electricshop.Controller;



import java.io.IOException;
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
import lk.ijse.electricshop.Db.Dbconnection;
import lk.ijse.electricshop.Dto.StockDto;
import lk.ijse.electricshop.Model.Stockmodel;

public class StockController implements Initializable  {
    
    @FXML
    private TextField txtid;


    @FXML
    private TextField txtname;
    
    @FXML
    private TextField txtprice;
    
    @FXML
    private TextField txtquantity;
    
    @FXML
    private TableView tableCustomer;
    
    
    
    @FXML
    private TableColumn tableid;
    
    @FXML
    private TableColumn tablename;
    
    
    
    @FXML
    private TableColumn tableprice;
    
    
    
    @FXML
    private TableColumn tablequantity;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
     
        
        tableid.setCellValueFactory(new PropertyValueFactory<>("product_id"));
        tablename.setCellValueFactory(new PropertyValueFactory<>("product_name"));
        tableprice.setCellValueFactory(new PropertyValueFactory<>("product_price"));
        tablequantity.setCellValueFactory(new PropertyValueFactory<>("product_quantity"));
        
        loadCustomerTable();
        
    }
    
    
    private final Stockmodel customerModel = new Stockmodel();

    
   
    
    
    @FXML
    private void saveProduct() {
      
        String product_name =  txtname.getText();
        String product_price = txtprice.getText();
        String product_quantity =  txtquantity.getText();
        
        System.out.println(product_name+ " - " +product_price+ " - " +product_quantity);
        
        try {
            
            
            Stockmodel stockmodel =new  Stockmodel();
            boolean isSave =stockmodel.saveProduct(product_name,Double.parseDouble(product_price),Integer.parseInt(product_quantity));
            
             if(isSave) {
                 
                 Alert alert = new Alert(Alert.AlertType.INFORMATION);
                 alert.setTitle("product Mgt");
                 alert.setHeaderText("product saved successfully!");
                 alert.show();
                 resetFeild();
                 loadCustomerTable();
                 
             } else {
                 
                 Alert alert = new Alert(Alert.AlertType.ERROR);
                 alert.setTitle("product Mgt");
                 alert.setHeaderText("Something went wrong!");
                 alert.show();
                 
             }
             
        } catch(Exception e) {
            e.printStackTrace();
        }
        
        System.out.println("Saved!!!");
        
    }
        
    @FXML
    private void handleProduct(KeyEvent event) {
         
           try {
            if(event.getCode() == KeyCode.ENTER) {
                String product_id =txtid.getText();

                Dbconnection dbc = Dbconnection.getInstance();
                Connection conn = dbc.getConnection();
                String sql = "SELECT * FROM Product WHERE product_id=?";
                
                PreparedStatement ptsm = conn.prepareStatement(sql);
                ptsm.setInt(1, Integer.parseInt(product_id));
                
                
            
                ResultSet rs = ptsm.executeQuery();
                
                if(rs.next()) {
                    int pid = rs.getInt("product_id");
                    String pname = rs.getString("product_name");
                    double Price = rs.getDouble("product_price");
                    int pquantity = rs.getInt("product_quantity");
                
                    txtname.setText(pname);
                    txtprice.setText(String.valueOf(Price));
                    txtquantity.setText(String.valueOf(pquantity));
                } else {
                    new Alert(Alert.AlertType.ERROR, "product not found!").show();
                }
            }
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
           
   }
     
    @FXML
     private void updateProduct() {
         String product_id =txtid.getText();
         String product_name = txtname.getText();
         String product_price = txtprice.getText();
         String product_quantity = txtquantity.getText();  
         
         
           try {
               Stockmodel customermodel =new Stockmodel();
               boolean isSave =customermodel.updateProduct(product_id,product_name,Double.parseDouble(product_price),Integer.parseInt(product_quantity));
                
                if (isSave) {
                     Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("product Mgt");
                    alert.setHeaderText("update successfully!");
                    alert.show();
                    resetFeild();
                    loadCustomerTable();
                   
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
     private void deleteProduct() {
         
         
            String product_id=txtid.getText();
        
           try {
                
               Stockmodel customermodel =new  Stockmodel();
               boolean isSave =customermodel.deleteProduct(product_id);
                
                if (isSave) {
                     Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Product Mgt");
                    alert.setHeaderText("delete successfully!");
                    alert.show();
                    loadCustomerTable();
                   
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
     private void resetProduct(){
         
         
         resetFeild();
         
         
         
     }
     
     private void resetFeild(){
         
         txtid.setText("");
         txtname.setText("");
         txtprice.setText("");
         txtquantity.setText("");
         
         
         
         
         
         
         
     }
     
     
      private void loadCustomerTable() {
    
          try {
        
            List<StockDto> customerList = customerModel.getAllCustomers();
            
            ObservableList<StockDto> obList = FXCollections.observableArrayList();
            
            for (StockDto customerDTO : customerList) {
                obList.add(customerDTO);
            }
            
            tableCustomer.setItems(obList);
            
        } catch(Exception e) {
            e.printStackTrace();
        }
        
    }
     
    

    
    
}
