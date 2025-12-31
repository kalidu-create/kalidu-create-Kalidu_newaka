/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Model;





import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import lk.ijse.electricshop.Dto.CustomerDto;
import lk.ijse.electricshop.Db.Dbconnection;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;



public class Customermodel {
    
    public boolean saveCustomer(String client_name,String contactnumber) throws SQLException{
        
        
        System.out.println(client_name );
        
        Dbconnection dbc = Dbconnection.getInstance();
        Connection conn = dbc.getConnection();
            
        String sql = "INSERT INTO Client (client_name , contactnumber) VALUES (?,?)";
             
        PreparedStatement pstm = conn.prepareStatement(sql);
             pstm.setString(1, client_name);
             pstm.setString(2, contactnumber);
            
             
             
             int results = pstm.executeUpdate();
             
             
             return results>0;
             
             
             
    
             
     }
    
    public boolean updateCustomer(int client_id,String client_name,String contactnumber)throws SQLException{
           
        System.out.println(client_name );
        
        Dbconnection dbc = Dbconnection.getInstance();
        Connection conn = dbc.getConnection();
            
        String sql ="UPDATE Client SET client_name=?, contactnumber=? WHERE  client_id=?";
             
        PreparedStatement pstm = conn.prepareStatement(sql);
             pstm.setString(1, client_name);
             pstm.setString(2, contactnumber);
            
             pstm.setInt(3, client_id);
             
             int results = pstm.executeUpdate();
             
             
             return results>0;
             
             
             
        
        
        
        
        
 }
    
    
    
    public boolean deleteCustomer(int client_id) throws SQLException{
        
                
                Dbconnection dbc = Dbconnection.getInstance();
                Connection conn = dbc.getConnection();
                String sql="DELETE  FROM Client  Where  client_id=?";
                PreparedStatement ptsm = conn.prepareStatement(sql);
                
               
                ptsm.setInt(1, client_id);
                
                int result = ptsm.executeUpdate();
                
                return result>0;
        
    }
    
    
    
     public CustomerDto searchCustomer(int client_id) throws SQLException {
                Connection conn = Dbconnection.getInstance().getConnection();
                String sql = "SELECT * FROM Client WHERE client_id=?";
                
                PreparedStatement ptsm = conn.prepareStatement(sql);
                ptsm.setInt(1, client_id);
            
                ResultSet rs = ptsm.executeQuery();
                
                CustomerDto customerDTO = null;
                
                if(rs.next()) {
                    int cusid = rs.getInt("client_id");
                    String cusName = rs.getString("client_name");
                    String cusContact = rs.getString("contactnumber");
                   
                   
                    
                    customerDTO = new CustomerDto(cusid, cusName , cusContact);
                }
                
                return customerDTO;
    }
     
     
      public List<CustomerDto> getAllCustomers() throws SQLException {
        Connection conn = Dbconnection.getInstance().getConnection();
        
        String sql = "SELECT * FROM Client ORDER BY client_id ";
        
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        ResultSet rs = pstm.executeQuery();
        
        List<CustomerDto> customerList =  new ArrayList<>();
        
        while(rs.next()) {
            int cusId = rs.getInt("client_id");
            String cusName = rs.getString("client_name");
            String cusContact = rs.getString("contactnumber");
           
           
            
            CustomerDto customerDTO = new CustomerDto(cusId, cusName ,cusContact);
            customerList.add(customerDTO);
        }
        
        return customerList;
        
    }
      
      
      
    public void printCustomerReport() throws JRException, SQLException {
        
        Dbconnection dbc = Dbconnection.getInstance();
        Connection conn = dbc.getConnection();
        
        
        InputStream reportObject = getClass().getResourceAsStream("/lk/ijse/electricshop/reports/customer.jrxml");
        
       
        JasperReport jr = JasperCompileManager.compileReport(reportObject);
        
        
        JasperPrint jp = JasperFillManager.fillReport(jr, null, conn); 
        
       
        JasperViewer.viewReport(jp, false);
        
    }
      
      
    
    
    
   
    
    
}

