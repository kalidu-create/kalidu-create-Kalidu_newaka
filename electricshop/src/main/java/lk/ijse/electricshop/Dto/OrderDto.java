/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.electricshop.Dto;


import java.util.Date;
import java.util.List;

public class OrderDto {
    private int orderId;
    private int customerId;
    private Date orderDate;
    List<OrderStockDto> orderItems;

    public OrderDto() {
    }

    public OrderDto(int orderId, int customerId, Date orderDate, List<OrderStockDto> orderItems) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.orderItems = orderItems;
    }

    public OrderDto(int customerId, Date orderDate, List<OrderStockDto> orderItems) {
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.orderItems = orderItems;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public List<OrderStockDto> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderStockDto> orderItems) {
        this.orderItems = orderItems;
    }

    @Override
    public String toString() {
        return "OrderDTO{" + "orderId=" + orderId + ", customerId=" + customerId + ", orderDate=" + orderDate + ", orderItems=" + orderItems + '}';
    }
}