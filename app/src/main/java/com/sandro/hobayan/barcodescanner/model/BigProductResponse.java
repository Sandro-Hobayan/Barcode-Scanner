package com.sandro.hobayan.barcodescanner.model;

import com.google.gson.annotations.SerializedName;

public class BigProductResponse {
    @SerializedName("title")
    private String title;

    @SerializedName("manufacturer")
    private String manufacturer;

    @SerializedName("image")
    private String image;

    public Product toProduct() {
        Product p = new Product();
        p.setProductName(title);
        p.setBrand(manufacturer);
        p.setImageUrl(image);
        return p;
    }
}