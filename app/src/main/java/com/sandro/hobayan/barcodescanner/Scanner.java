package com.sandro.hobayan.barcodescanner;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;

import com.journeyapps.barcodescanner.CaptureActivity;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;
import com.sandro.hobayan.barcodescanner.model.Product;
import com.sandro.hobayan.barcodescanner.model.BigProductResponse;
import com.sandro.hobayan.barcodescanner.network.ProductApi;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Scanner extends AppCompatActivity {

    Button scanButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.scanner);

        scanButton = findViewById(R.id.scan_button);
        scanButton.setOnClickListener(v -> startScanning());
    }

    private void startScanning() {
        ScanOptions options = new ScanOptions();
        options.setPrompt("Scan a barcode");
        options.setBeepEnabled(true);
        options.setOrientationLocked(true);
        options.setCaptureActivity(CaptureActivity.class);
        barcodeLauncher.launch(options);
    }

    private final ActivityResultLauncher<ScanOptions> barcodeLauncher = registerForActivityResult(
            new ScanContract(),
            result -> {
                if (result.getContents() != null) {
                    String scannedCode = result.getContents();
                    fetchProductInfo(scannedCode);
                }
            }
    );

    private void fetchProductInfo(String barcode) {
        ProductApi api = ApiClient.getClient().create(ProductApi.class);
        Call<BigProductResponse> call = api.getProduct(barcode);

        call.enqueue(new Callback<BigProductResponse>() {
            @Override
            public void onResponse(Call<BigProductResponse> call, Response<BigProductResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Product product = response.body().toProduct();
                    Intent intent = new Intent(Scanner.this, ScannedProductDetails.class);
                    intent.putExtra("name", product.getProductName());
                    intent.putExtra("brand", product.getBrand());
                    intent.putExtra("image", product.getImageUrl());
                    startActivity(intent);
                } else {
                    Toast.makeText(Scanner.this, "Product not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<BigProductResponse> call, Throwable t) {
                Toast.makeText(Scanner.this, "API call failed: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
