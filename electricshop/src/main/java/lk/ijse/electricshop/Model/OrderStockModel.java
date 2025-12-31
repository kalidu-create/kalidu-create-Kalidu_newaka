/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Model;


import java.sql.SQLException;
import java.util.List;
import lk.ijse.electricshop.Dto.OrderStockDto;
import lk.ijse.electricshop.Util.CrudUtil;

public class OrderStockModel{

    private Stockmodel itemModel = new Stockmodel();
    
    public boolean saveOrderItems(int orderId, List<OrderStockDto> orderItemList) throws Exception {
        
        for (OrderStockDto orderItemDTO : orderItemList) {
            if(CrudUtil.execute(
                    "INSERT INTO Order_Product (order_id, product_id, Product_quantity, product_price) VALUES (?,?,?,?)", 
                    orderId,
                    orderItemDTO.getItemId(),
                    orderItemDTO.getProduct_quantity(),
                    
                    orderItemDTO.getProduct_price())) {
                
                if(!itemModel.decreaseItemQty(orderItemDTO.getItemId(), orderItemDTO.getProduct_quantity())) {
                    // something went wrong
                    throw new Exception("Something went wrong when decreasing qty");
                }
                
            } else {
                // something went wrong
                throw new Exception("Something went wrong when inserting data into order items");
            }
        
        }
        
        return true;
    }
    
    
}
