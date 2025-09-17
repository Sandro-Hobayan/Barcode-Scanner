package com.sandro.hobayan.barcodescanner;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    public static Retrofit getClient() {
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(chain -> {
                    Request newRequest = chain.request().newBuilder()
                            .header("x-rapidapi-host", "big-product-data.p.rapidapi.com")
                            .header("x-rapidapi-key", "YOUR_API_KEY") // Replace with your actual key
                            .header("User-Agent", "BarcodeScannerApp/1.0")
                            .build();
                    return chain.proceed(newRequest);
                })
                .build();

        return new Retrofit.Builder()
                .baseUrl("https://big-product-data.p.rapidapi.com/")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }
}
