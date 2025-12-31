/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Model;


import lk.ijse.electricshop.Dto.StockDto;
import lk.ijse.electricshop.Db.Dbconnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import lk.ijse.electricshop.Dto.StockDto;
import lk.ijse.electricshop.Util.CrudUtil;





public class Stockmodel {
    
    public boolean saveProduct(String  product_name,double product_price,int product_quantity) throws SQLException{
        
        
        System.out.println(product_name+ " - " + product_price+ " - " +product_quantity);
        
        Dbconnection dbc = Dbconnection.getInstance();
        Connection conn = dbc.getConnection();
            
        String sql = "INSERT INTO Product(product_name,product_price,product_quantity) VALUES (?,?,?)";
             
        PreparedStatement pstm = conn.prepareStatement(sql);
             pstm.setString(1, product_name);
             pstm.setDouble(2, product_price);
             pstm.setDouble(3, product_quantity);
             
             int results = pstm.executeUpdate();
             
             
             return results>0;
             
             
             
    
             
    }
    
    public boolean updateProduct(String product_id,String  product_name,double product_price,int product_quantity)throws SQLException{
           
        System.out.println(product_name+ " - " +product_price+ " - " +product_quantity);
        
        Dbconnection dbc = Dbconnection.getInstance();
        Connection conn = dbc.getConnection();
            
        String sql ="UPDATE Product SET Product_name=?,product_price=?,product_quantity=? WHERE  product_id=?";
             
        PreparedStatement pstm = conn.prepareStatement(sql);
             pstm.setString(1, product_name);
             pstm.setDouble(2, product_price);
             pstm.setDouble(3, product_quantity);
             pstm.setInt(4, Integer.parseInt(product_id));
             
             int results = pstm.executeUpdate();
             
             
             return results>0;
             
          
 }
    
    
    
    public boolean deleteProduct(String product_id) throws SQLException{
        
                
                Dbconnection dbc = Dbconnection.getInstance();
                Connection conn = dbc.getConnection();
                String sql="DELETE  FROM Product  Where  product_id=?";
                PreparedStatement ptsm = conn.prepareStatement(sql);
                
               
                ptsm.setInt(1, Integer.parseInt(product_id));
                
                int result = ptsm.executeUpdate();
                
                return result>0;
        
    }
    
    
    
     public StockDto searchProduct(String product_id) throws SQLException {
                Connection conn = Dbconnection.getInstance().getConnection();
                String sql = "SELECT * FROM Product WHERE product_id=?";
                
                PreparedStatement ptsm = conn.prepareStatement(sql);
                ptsm.setInt(1, Integer.parseInt(product_id));
            
                ResultSet rs = ptsm.executeQuery();
                
                StockDto customerDTO = null;
                
                if(rs.next()) {
                    int pid = rs.getInt("product_id");
                    String pname = rs.getString("product_name");
                    double price= rs.getDouble("product_price");
                    int pquantity = rs.getInt("product_quantity");
                    
                    customerDTO = new StockDto(pid, pname, price, pquantity);
                }
                
                return customerDTO;
    }
     
     
      public List<StockDto> getAllCustomers() throws SQLException {
        Connection conn = Dbconnection.getInstance().getConnection();
        
        String sql = "SELECT * FROM Product ORDER BY product_id ";
        
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        ResultSet rs = pstm.executeQuery();
        
        List<StockDto> customerList =  new ArrayList<>();
        
        while(rs.next()) {
            int pid = rs.getInt("product_id");
            String pname = rs.getString("product_name");
            double price = rs.getDouble("product_price");
            int pquantity = rs.getInt("product_quantity");
            
            StockDto customerDTO = new StockDto(pid, pname, price, pquantity);
            customerList.add(customerDTO);
        }
        
        return customerList;
        
    }
       public boolean decreaseItemQty(int product_id, int product_quantity) throws SQLException {
    
        boolean isUpdated = CrudUtil.execute("UPDATE Product SET product_quantity=product_quantity-? WHERE product_id=?",
                product_quantity,
                product_id);
        
        return isUpdated;
    }
    
}
