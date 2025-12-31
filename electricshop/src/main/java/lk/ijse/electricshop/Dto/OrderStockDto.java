/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Dto;


public class OrderStockDto {
    private int orderItemId;
    private int itemId;
    private int Product_quantity;
    private double product_price;

    public OrderStockDto() {
    }

    public OrderStockDto(int itemId, int Product_quantity, double product_price) {
        this.itemId = itemId;
        this.Product_quantity = Product_quantity;
        this.product_price = product_price;
    }
    
    

    public OrderStockDto(int orderItemId, int itemId, int Product_quantity, double product_price) {
        this.orderItemId = orderItemId;
        this.itemId = itemId;
        this.Product_quantity = Product_quantity;
        this.product_price = product_price;
    }

    public int getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public int getProduct_quantity() {
        return Product_quantity;
    }

    public void setProduct_quantity(int Product_quantity) {
        this.Product_quantity = Product_quantity;
    }

    public double getProduct_price() {
        return product_price;
    }

    public void setProduct_price(double product_price) {
        this.product_price = product_price;
    }

    @Override
    public String toString() {
        return "OrderStockDto{" + "orderItemId=" + orderItemId + ", itemId=" + itemId + ", Product_quantity=" + Product_quantity + ", product_price=" + product_price + '}';
    }
    
    

    
}