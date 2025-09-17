package com.sandro.hobayan.barcodescanner.network;

import com.sandro.hobayan.barcodescanner.model.BigProductResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ProductApi {
    @GET("gtin/{barcode}")
    Call<BigProductResponse> getProduct(@Path("barcode") String barcode);
}