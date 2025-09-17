package com.sandro.hobayan.barcodescanner;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.squareup.picasso.Picasso;

public class ScannedProductDetails extends AppCompatActivity {

    TextView nameView, brandView;
    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scanned_product_details);

        nameView = findViewById(R.id.product_name);
        brandView = findViewById(R.id.product_brand);
        imageView = findViewById(R.id.product_image);

        String name = getIntent().getStringExtra("name");
        String brand = getIntent().getStringExtra("brand");
        String imageUrl = getIntent().getStringExtra("image");

        nameView.setText(name != null ? name : "Unknown Product");
        brandView.setText(brand != null ? brand : "Unknown Brand");

        Picasso.get()
                .load(imageUrl)
                .placeholder(R.drawable.placeholder_image)
                .error(R.drawable.error_image)
                .into(imageView);
    }
}
