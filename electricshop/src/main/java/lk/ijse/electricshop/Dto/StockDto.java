/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Dto;


public class StockDto{
    private int product_id;
    private String product_name;
    private double product_price;
    private int product_quantity;

    public StockDto() {
    }

    public StockDto(String product_name,double product_price,int product_quantity) {
        this.product_name = product_name;
        this.product_price = product_price;
        this.product_quantity = product_quantity;
    }

    public StockDto(int product_id, String product_name,double product_price,int product_quantity){
        this.product_id = product_id;
        this.product_name = product_name;
        this.product_price = product_price;
        this.product_quantity = product_quantity;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public void setProduct_price(double product_price) {
        this.product_price = product_price;
    }

    public void setProduct_quantity(int product_quantity) {
        this.product_quantity = product_quantity;
    }

    public int getProduct_id() {
        return product_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public double getProduct_price() {
        return product_price;
    }

    public int getProduct_quantity() {
        return product_quantity;
    }

    @Override
    public String toString() {
        return "StockDto{" + "productid=" +product_id+", productname=" +product_name+ ",productprice="+product_price+ ", productquantity=" +product_quantity+ '}';
    }

    
    
    
}

