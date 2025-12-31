/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Model;




    





import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import lk.ijse.electricshop.Dto.SalespersonDto;
import lk.ijse.electricshop.Db.Dbconnection;


public class Salespersonmodel{


    
    public boolean saveCustomer(String sale_name,String contactnumber) throws SQLException{
        
        
        System.out.println(sale_name );
        
        Dbconnection dbc = Dbconnection.getInstance();
        Connection conn = dbc.getConnection();
            
        String sql = "INSERT INTO SalesPerson (sale_name ,contactnumber) VALUES (?,?)";
             
        PreparedStatement pstm = conn.prepareStatement(sql);
             pstm.setString(1,sale_name);
             pstm.setString(2,contactnumber);
             
             
             int results = pstm.executeUpdate();
             
             
             return results>0;
             
             
             
    
             
     }
    
    public boolean updateCustomer(int sale_id,String sale_name,String contactnumber )throws SQLException{
           
        System.out.println(sale_name);
        
        Dbconnection dbc = Dbconnection.getInstance();
        Connection conn = dbc.getConnection();
            
        String sql ="UPDATE SalesPerson SET sale_name=?, contactnumber=? WHERE  sale_id=?";
             
        PreparedStatement pstm = conn.prepareStatement(sql);
             pstm.setString(1,sale_name);
             pstm.setString(2,contactnumber);
            
             pstm.setInt(3, sale_id);
             
             int results = pstm.executeUpdate();
             
             
             return results>0;
             
             
             
        
        
        
        
        
 }
    
    
    
    public boolean deleteCustomer(int sale_id) throws SQLException{
        
                
                Dbconnection dbc = Dbconnection.getInstance();
                Connection conn = dbc.getConnection();
                String sql="DELETE  FROM SalesPerson  Where  sale_id=?";
                PreparedStatement ptsm = conn.prepareStatement(sql);
                
               
                ptsm.setInt(1, sale_id);
                
                int result = ptsm.executeUpdate();
                
                return result>0;
        
    }
    
    
    
     public SalespersonDto searchCustomer(int sale_id) throws SQLException {
                Connection conn = Dbconnection.getInstance().getConnection();
                String sql = "SELECT * FROM SalesPerson WHERE sale_id=?";
                
                PreparedStatement ptsm = conn.prepareStatement(sql);
                ptsm.setInt(1, sale_id);
            
                ResultSet rs = ptsm.executeQuery();
                
                SalespersonDto customerDTO = null;
                
                if(rs.next()) {
                    int cusid = rs.getInt("sale_id");
                    String cusName = rs.getString("sale_name");
                    String cusContact = rs.getString("contactnumber");
                   
                    
                    customerDTO = new SalespersonDto(cusid, cusName ,cusContact);
                }
                
                return customerDTO;
    }
     
     
      public List<SalespersonDto> getAllCustomers() throws SQLException {
        Connection conn = Dbconnection.getInstance().getConnection();
        
        String sql = "SELECT * FROM SalesPerson ORDER BY sale_id ";
        
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        ResultSet rs = pstm.executeQuery();
        
        List<SalespersonDto> customerList =  new ArrayList<>();
        
        while(rs.next()) {
            int cusId = rs.getInt("sale_id");
            String cusName = rs.getString("sale_name");
            String cusContact = rs.getString("contactnumber");
           
           
            
            SalespersonDto customerDTO = new SalespersonDto(cusId, cusName ,cusContact);
            customerList.add(customerDTO);
        }
        
        return customerList;
        
        }
      

}
    
    
    
   
    
    



    

