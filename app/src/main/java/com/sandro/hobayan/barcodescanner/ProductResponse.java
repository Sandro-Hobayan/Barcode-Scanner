package com.sandro.hobayan.barcodescanner;

import com.google.gson.annotations.SerializedName;
import com.sandro.hobayan.barcodescanner.model.Product;

public class ProductResponse {
    @SerializedName("product")
    private Product product;

    public Product getProduct() {
        return product;
    }
}

