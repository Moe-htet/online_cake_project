
package com.onlinecakeshop.model;

public class Cake {
    private int cakeId;
    private int categoryId;
    private String name;
    private String flavor;
    private String size;
    private double price;
    private int stock;
    // getters/setters
    public int getCakeId() { return cakeId; }
    public void setCakeId(int cakeId) { this.cakeId = cakeId; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getFlavor() { return flavor; }
    public void setFlavor(String flavor) { this.flavor = flavor; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}
