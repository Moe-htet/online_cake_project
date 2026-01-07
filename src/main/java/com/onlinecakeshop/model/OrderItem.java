
package com.onlinecakeshop.model;

public class OrderItem {
    private int orderItemId;
    private int orderId;
    private int cakeId;
    private int quantity;
    private String customMessage;
    private double price;
    // getters/setters
    public int getOrderItemId() { return orderItemId; }
    public void setOrderItemId(int orderItemId) { this.orderItemId = orderItemId; }
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public int getCakeId() { return cakeId; }
    public void setCakeId(int cakeId) { this.cakeId = cakeId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getCustomMessage() { return customMessage; }
    public void setCustomMessage(String customMessage) { this.customMessage = customMessage; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
