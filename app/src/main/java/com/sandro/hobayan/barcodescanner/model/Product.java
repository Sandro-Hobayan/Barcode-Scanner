package com.sandro.hobayan.barcodescanner.model;

public class Product {
    private String productName;
    private String brand;
    private String imageUrl;

    public String getProductName() { return productName; }
    public void setProductName(String name) { this.productName = name; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
