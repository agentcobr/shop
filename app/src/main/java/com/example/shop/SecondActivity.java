package com.example.shop;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    private TextView shopTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        shopTv = findViewById(R.id.shopTv);

        Shop shop = (Shop) getIntent().getSerializableExtra("shop");

        if (shop != null) {
            String displayText = "Thing: " + shop.getThing() + "\n" +
                    "Made in: " + shop.getMadein() + "\n" +
                    "Price: " + shop.getPriceThing() + "\n" +
                    "Quentity: " + shop.getQuantity();

            shopTv.setText(displayText);
        } else {
            shopTv.setText("EMPTYYY!!!");
        }
    }
}