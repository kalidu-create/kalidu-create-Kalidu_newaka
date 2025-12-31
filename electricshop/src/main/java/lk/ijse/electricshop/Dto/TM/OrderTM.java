/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Dto.TM;

public class OrderTM {
    private int itemId;
    private String itemName;
    private double unitPrice;
    private int orderQTY;
    private double itemTotal;

    public OrderTM() {
    }

    public OrderTM(int itemId, String itemName, double unitPrice, int orderQTY, double itemTotal) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.orderQTY = orderQTY;
        this.itemTotal = itemTotal;
    }
    

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getOrderQTY() {
        return orderQTY;
    }

    public void setOrderQTY(int orderQTY) {
        this.orderQTY = orderQTY;
    }

    public double getItemTotal() {
        return itemTotal;
    }

    public void setItemTotal(double itemTotal) {
        this.itemTotal = itemTotal;
    }

    @Override
    public String toString() {
        return "OrderTM{" + "itemId=" + itemId + ", itemName=" + itemName + ", unitPrice=" + unitPrice + ", orderQTY=" + orderQTY + ", itemTotal=" + itemTotal + '}';
    }
}