/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Model;


import java.io.InputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import lk.ijse.electricshop.Db.Dbconnection;
import java.util.HashMap;
import java.util.Map;
import lk.ijse.electricshop.Dto.OrderDto;
import lk.ijse.electricshop.Util.CrudUtil;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

public class Ordermodel{
    
    private OrderStockModel orderItemModel = new OrderStockModel();
    
    public boolean placeOrder(OrderDto orderDTO) throws Exception {
                
        Connection conn = Dbconnection.getInstance().getConnection();
        
        try {
            conn.setAutoCommit(false);
            
            boolean isSavedOrder = CrudUtil.execute(
                "INSERT INTO Orders (date, client_id) VALUES (?,?)", 
                orderDTO.getOrderDate(),
                orderDTO.getCustomerId()
            );

            if(isSavedOrder) {
                ResultSet rs = CrudUtil.execute("SELECT order_id FROM Orders ORDER BY order_id DESC LIMIT 1");
                if(rs.next()) {
                    int latestOrderId = rs.getInt("order_id");

                    orderItemModel.saveOrderItems(latestOrderId, orderDTO.getOrderItems());
                    printOrderInvoice(latestOrderId);
                } else {
                 // something went wrong
                 throw new Exception("Something went wrong when finding order id");
                }

            } else {
                // something went wrong
                throw new Exception("Something went wrong when inserting order");
            }
            
            conn.commit();
            return true;
            
        } catch(Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
        
    }
    
    
     public void printOrderInvoice(int order_id) throws JRException, SQLException {
    
        
         Dbconnection dbc = Dbconnection.getInstance();
         Connection conn = dbc.getConnection();
        
       
        InputStream reportObject = getClass().getResourceAsStream("/lk/ijse/electricshop/reports/invoice.jrxml");
        
        
        JasperReport jr = JasperCompileManager.compileReport(reportObject); // this method thorws JRException
        
       
        
        Map<String, Object> params = new HashMap<>();
        params.put("ORDER_ID", order_id);
        
        JasperPrint jp = JasperFillManager.fillReport(jr, params, conn); // fillReport(japerreport, params, connection_obj)
        
        
        JasperViewer.viewReport(jp, false);
    
    }
    
}
