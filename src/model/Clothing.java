package model;


public class Clothing {
    private int productId;
    private String name;
    private double price;
    private String size;
    private String brand;


    public Clothing(int productId, String name, double price, String size, String brand) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.size = size;
        this.brand = brand;
    }


    public Clothing(String name, double price, String size, String brand) {
        this.name = name;
        this.price = price;
        this.size = size;
        this.brand = brand;
    }


    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getSize() { return size; }
    public String getBrand() { return brand; }


    @Override
    public String toString() {
        return productId + " | " + name + " | " + price + " | " + size + " | " + brand;
    }
}